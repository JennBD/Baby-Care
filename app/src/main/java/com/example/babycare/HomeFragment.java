package com.example.babycare;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HomeFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HomeFragment extends Fragment {




    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HomeFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment HomeFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;




    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_home, container, false);

        // Obtener una referencia al CardView
        CardView profileBabyCard = rootView.findViewById(R.id.profileBabyCard);
        CardView temperatureCard = rootView.findViewById(R.id.temperatureCard);
        CardView breastfeedingCard = rootView.findViewById(R.id.breastfeedingCard);
        CardView vaccinationCard = rootView.findViewById(R.id.vaccinationCard);
        CardView soundCard = rootView.findViewById(R.id.soundCard);
        CardView growthCard = rootView.findViewById(R.id.growthCard);
        CardView monitoringCard = rootView.findViewById(R.id.monitoringCard);

        // Agregar un OnClickListener al CardView
        profileBabyCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), ProfileBabyActivity.class);
                startActivity(intent);
            }
        });

        temperatureCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), TemperatureActivity.class);
                startActivity(intent);
            }
        });


        breastfeedingCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), BreastfeedingActivityList.class);
                startActivity(intent);
            }
        });



        soundCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), SoundListActivity.class);
                startActivity(intent);
            }
        });


        vaccinationCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), VaccineListActivity.class);
                startActivity(intent);
            }
        });



        growthCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), GrowthListActivity.class);
                startActivity(intent);
            }
        });



        monitoringCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para abrir ProfileBabyActivity
                Intent intent = new Intent(getActivity(), VideoActivity.class);
                startActivity(intent);
            }
        });

        return rootView;
    }







}