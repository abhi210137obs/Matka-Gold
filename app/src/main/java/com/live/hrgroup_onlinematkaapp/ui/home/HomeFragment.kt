package com.live.hrgroup_onlinematkaapp.ui.home


import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.Navigation
import com.live.hrgroup_onlinematkaapp.R
import com.live.hrgroup_onlinematkaapp.retrofitclass.RetrofitClass
import com.live.hrgroup_onlinematkaapp.Util.VibrationUtil
import com.live.hrgroup_onlinematkaapp.databinding.FragmentHomeBinding
import com.live.hrgroup_onlinematkaapp.fragmentviewmodel.FragmentHomeViewModel
import kotlinx.coroutines.launch


class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private val retrofitClass = RetrofitClass()
    val viewModal:FragmentHomeViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        lifecycleScope.launch{
            viewModal.fetchSliderData(requireContext())
        }
    }


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        setHasOptionsMenu(true)
        binding = DataBindingUtil.inflate(inflater,R.layout.fragment_home,container,false)
        val root = binding.root

        binding.swipeRefreshLayout.setOnRefreshListener{
            viewModal.fetchSliderData(requireContext())
            binding.swipeRefreshLayout.isRefreshing=false

        }
        binding.swipeRefreshLayout.isRefreshing=false
        binding.fragmenthome=viewModal
        binding.lifecycleOwner=viewLifecycleOwner
        binding.marqueeText.isSelected = true
        return root
    }


    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.home_screen, menu)
        val item = menu.findItem(R.id.walletbalance)
        val sh = activity?.getSharedPreferences("MySharedPref", AppCompatActivity.MODE_PRIVATE)
        val userId = sh?.getInt("id", 0)!!
        retrofitClass.fetchUserPointHome(item, userId, requireContext())
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.wallet -> {
                VibrationUtil.vibrate(requireContext(), 50)
                Navigation.findNavController(requireView()).navigate(R.id.nav_statement)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
