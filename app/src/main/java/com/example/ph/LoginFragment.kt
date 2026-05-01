package com.example.ph

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val drawerLayout =
                requireActivity().findViewById<DrawerLayout>(R.id.drawerLayout)

            val toolbar =
                requireActivity().findViewById<MaterialToolbar>(R.id.topAppBar)

            // 🔓 Activar menú
            drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)

            // 👁 Mostrar toolbar
            toolbar.visibility = View.VISIBLE

            // 🚀 IR A HOME
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, SaldosFragment())
                .commit()
        }
    }
}