package com.example.hyvinvointi;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.navigation.Navigation;


/**
 * Valikko käyttäjälle. Käyttäjä voi navigoida sovelluksen eri osiin tämän valikon avulla
 */
public class MenuFragment extends Fragment {

    /**
     * Oletuskonstruktori
     */
    public MenuFragment() {

    }

    /**
     * Luo fragmentin näkymän ja määrittelee ulkoasun
     *
     * @param inflater The LayoutInflater object that can be used to inflate
     * any views in the fragment,
     * @param container If non-null, this is the parent view that the fragment's
     * UI should be attached to.  The fragment should not add the view itself,
     * but this can be used to generate the LayoutParams of the view.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     *
     * @return Fragmentin näkymä
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menu, container, false);
    }

    /**
     * Kutsutaan kun näkymä luotu. Asettaa napit ja niiden kuuntelijat
     *
     * @param view The View returned by {@link #onCreateView(LayoutInflater, ViewGroup, Bundle)}.
     * @param savedInstanceState If non-null, this fragment is being re-constructed
     * from a previous saved state as given here.
     */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button btnSleep = view.findViewById(R.id.btnSleep);
        Button btnExercise = view.findViewById(R.id.btnExercise);
        Button btnViewEntries = view.findViewById(R.id.btnViewEntries);

        btnSleep.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_sleep)
        );

        btnExercise.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_exercise)
        );

        btnViewEntries.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_menu_to_entries)
        );
    }
}
