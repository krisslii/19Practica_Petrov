package com.example.practica19mobile;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class CustomDialogFragment extends DialogFragment {

    public interface NoticeDialogListener {
        void onDialogPositiveClick(String inputText);
    }

    private NoticeDialogListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (NoticeDialogListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement NoticeDialogListener");
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_custom, null);
        final EditText editText = view.findViewById(R.id.editTextDialog);

        Bundle args = getArguments();
        if (args != null) {
            editText.setText(args.getString("initial_text", ""));
        }

        builder.setView(view)
                .setTitle("Кастомный диалог")
                .setPositiveButton("ОК", (dialog, id) -> {
                    String input = editText.getText().toString();
                    listener.onDialogPositiveClick(input);
                })
                .setNegativeButton("Отмена", (dialog, id) -> dialog.cancel());

        return builder.create();
    }
}