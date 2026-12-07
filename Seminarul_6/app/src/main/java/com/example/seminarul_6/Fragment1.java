package com.example.seminarul_6;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class Fragment1 extends Fragment {

    public Fragment1() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_1, container, false);

        EditText editText = view.findViewById(R.id.editTextFragment);
        Button button = view.findViewById(R.id.buttonFragment);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textIntrodus = editText.getText().toString();
                Toast.makeText(getContext(), "Ati scris: " + textIntrodus, Toast.LENGTH_SHORT).show();

                Bundle result = new Bundle();
                result.putString("KEY", textIntrodus);
                getParentFragmentManager().setFragmentResult("FLAG", result);
                getParentFragmentManager().popBackStack();
            }
        });

        return view;
    }
}
