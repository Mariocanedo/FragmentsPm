package com.example.fragmentspm;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.fragmentspm.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    // paso1
    private ActivityMainBinding mBinding;
    private boolean isFragmentShow;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      //  setContentView(R.layout.activity_main);

        // paso 2 inflar la vista con Binding
        mBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mBinding.getRoot());


      mBinding.button.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {

              if(isFragmentShow){

                  CloseFragment();
              }else {

                  openFragment();
              }
          }
      });



    }


    // metodo para abrir el fragmento

    private void openFragment(){

        // instancia el fragmento que quiero desplegar
        BlankFragment blankFragment = new BlankFragment();
        FragmentManager manager = getSupportFragmentManager();


        // activar transacción

        FragmentTransaction transaction = manager.beginTransaction()
                .replace(mBinding.Contenedor.getId(),blankFragment,BlankFragment.class.getSimpleName());



        transaction.commit();
        mBinding.button.setText("ABRIR");
        isFragmentShow= true;
    }



    // metodo para cerrar  fragmento

    private void CloseFragment() {

        FragmentManager manager = getSupportFragmentManager();
        // instancia el fragmento que quiero desplegar
        BlankFragment blankFragment = (BlankFragment) manager.findFragmentById(mBinding.Contenedor.getId());



        if (blankFragment != null) {

        // activar transacción

        FragmentTransaction transaction = manager.beginTransaction();

                transaction.remove(blankFragment).commit();

        mBinding.button.setText("CERRAR");
        isFragmentShow = false;

    }}

}