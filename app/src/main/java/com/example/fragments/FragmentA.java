package com.example.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class FragmentA extends Fragment {

    public FragmentA() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //android.view.LayoutInflater.inflate() is a fundamental method in Android development used to convert an XML layout resource into its corresponding View objects. This process is known as "inflating" a layout.
        //The primary purpose of inflate() is to dynamically create View objects from XML layout definitions at runtime.
        /*
        resource:
The ID of the XML layout resource to inflate (e.g., R.layout.my_custom_layout).
root:
An optional ViewGroup to be the parent of the inflated hierarchy. If provided and attachToRoot is true, the inflated views will be added to this parent.
attachToRoot:
A boolean indicating whether the inflated view hierarchy should be immediately attached to the root ViewGroup.
If true, the inflated views are added to the root and the root is returned.
If false, the inflated views are returned as a standalone View object, and you are responsible for adding them to a parent later if desired. This is common when you need to configure the inflated view before adding it to a parent.
         */

        View view= inflater.inflate(R.layout.fragment_a, container, false);

        return view;
    }
}