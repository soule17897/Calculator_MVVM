package com.example.calculatrice;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.calculatrice.databinding.FragmentCalculatorBinding;
import com.example.calculatrice.databinding.FragmentWelcomeBinding;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CalculatorFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CalculatorFragment extends Fragment {

    private FragmentCalculatorBinding binding;
    private CalculatorViewModel viewModel;

    private ArrayList<Button> numbers = new ArrayList<>();
    private ArrayList<Button> operations = new ArrayList<>();



    public CalculatorFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static CalculatorFragment newInstance() {
        CalculatorFragment fragment = new CalculatorFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this).get(CalculatorViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        binding = FragmentCalculatorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        numbers.add(binding.button0);
        numbers.add(binding.button1);
        numbers.add(binding.button2);
        numbers.add(binding.button3);
        numbers.add(binding.button4);
        numbers.add(binding.button5);
        numbers.add(binding.button6);
        numbers.add(binding.button7);
        numbers.add(binding.button8);
        numbers.add(binding.button9);


        for (Button b : numbers) {
            b.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("SetTextI18n")
                @Override
                public void onClick(View v) {
                    String actualText = String.valueOf(binding.calculatorTextEditor.getText());
                    binding.calculatorTextEditor.setText(actualText + b.getText());

                    if (!viewModel.isLastSaisieOperator()) {
                        viewModel.setOp1(viewModel.getOp1() + b.getText());
                        Log.d("TAG 1 : CalcFrag", viewModel.getOp1());
                    } else {
                        viewModel.setOp2(viewModel.getOp2() + b.getText());
                        Log.d("TAG 2 : CalcFrag", viewModel.getOp2());
                    }
                }
            });
        }

        operations.add(binding.buttonDivide);
        operations.add(binding.buttonComma);
        operations.add(binding.buttonPlus);
        operations.add(binding.buttonMinus);
        operations.add(binding.buttonMultiply);
        operations.add(binding.buttonModulo);

        for (Button b : operations) {
            b.setOnClickListener(new View.OnClickListener() {
                @SuppressLint("SetTextI18n")
                @Override
                public void onClick(View v) {
                    String actualText = String.valueOf(binding.calculatorTextEditor.getText());
                    binding.calculatorTextEditor.setText(actualText + b.getText());
                    viewModel.setLastSaisieOperator(true);
                    viewModel.operation.postValue(b.getText().toString());
                    //Log.d("TAG : CalcFrag", viewModel.operation.getValue());
                }
            });

            viewModel.res.observe(getViewLifecycleOwner(), new Observer<String>() {
                @Override
                public void onChanged(String s) {
                    updateResView(s);
                }
            });

            binding.buttonEqual.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    viewModel.calculate();
                }
            });


            binding.buttonCE.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    viewModel.reset();
                    binding.calculatorTextEditor.setText("");
                }
            });

            binding.buttonC.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    viewModel.reset();
                    binding.calculatorTextEditor.setText("");
                }
            });

            binding.buttonComma.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String actualText = String.valueOf(binding.calculatorTextEditor.getText());
                    binding.calculatorTextEditor.setText(actualText + binding.buttonComma.getText());
                    if (!viewModel.isLastSaisieOperator()) {
                        viewModel.setOp1(viewModel.getOp1() + binding.buttonComma.getText());
                        Log.d("TAG : CalcFrag", viewModel.getOp1());
                    } else {
                        viewModel.setOp2(viewModel.getOp2() + binding.buttonComma.getText());
                        Log.d("TAG : CalcFrag", viewModel.getOp2());
                    }
                }
            });
        }

    }

    public void updateResView(String res){
        binding.calculatorTextEditor.setText(res);
    }


}