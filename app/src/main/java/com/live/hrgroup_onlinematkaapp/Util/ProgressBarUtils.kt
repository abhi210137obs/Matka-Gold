package com.live.hrgroup_onlinematkaapp.Util

import android.app.ProgressDialog
import android.content.Context

object ProgressBarUtils {
    private var progressDialog: ProgressDialog? = null
    fun showProgressBar(context: Context?, message: String?) {
        progressDialog = ProgressDialog(context)
        progressDialog!!.setMessage(message)
        progressDialog!!.setCancelable(false)
        progressDialog!!.show()
    }

    fun hideProgressBar() {
        if (progressDialog != null && progressDialog!!.isShowing) {
            progressDialog!!.dismiss()
        }
    }
}