package com.himan.nutrical

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Rect
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.util.Log
import android.util.TypedValue
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.himan.nutrical.databinding.ActivityMainBinding
import kotlinx.coroutines.delay


class MainActivity : AppCompatActivity() {

    val TAG = "TAG"
    lateinit var binding: ActivityMainBinding

    //var backPressed =false

    //var isKeyboardVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            //isKeyboardVisible = insets.isVisible(WindowInsetsCompat.Type.ime())

// Hide keyboard and hide cursor blinking on touching the screen
// All of these following methods will work to hide the keyboard and switch the focus from the EditText to root layout

            /*binding.root.setOnTouchListener { view, event ->
                if (event.action == MotionEvent.ACTION_DOWN) {
                    // detect touch
                    view.requestFocus()
                    val imm = view.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(view.windowToken, 0)
                }
                false
            }*/

            /*currentFocus?.let { view ->
                if (view is EditText) {
                    binding.root.setOnClickListener {
                        binding.root.requestFocus()
                        val imm = view.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                        imm.hideSoftInputFromWindow(view.windowToken, 0)
                    }
                }
            }*/

            /*currentFocus?.let { view ->
                binding.root.setOnClickListener {
                    if (view is EditText) {
                        binding.root.requestFocus()
                        val imm = view.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                        imm.hideSoftInputFromWindow(view.windowToken, 0)
                    }
                }
            }*/

            insets
        }

        setAddTextChangedListeners()


// Tried many approaches suggested my ChatGPT, but none of them worked
//        binding.mainConstraintLayout.setOnClickListener {
//            val current = currentFocus
//
//            if (current is EditText) {
//                ////current.clearFocus()
//                //binding.main.requestFocus()
//
//                /*val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//                currentFocus?.let {
//                    it.clearFocus()
//                    imm.hideSoftInputFromWindow(it.windowToken, 0)
//                }*/
//
//                /*current.post {
//                    val imm = current.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
//                    imm.hideSoftInputFromWindow(current.windowToken, 0)
//                }*/
//
//                /*Handler(Looper.getMainLooper()).postDelayed({
//                    // hide keyboard
//                    val imm = current.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
//                    imm.hideSoftInputFromWindow(current.windowToken, 0)
//                }, 5000)*/
//
//                /*val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
//                imm.hideSoftInputFromWindow(current.windowToken, 0)
//                // 🔥 Force IME to close session
//                window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
//                //window.decorView.clearFocus()*/
//
//                /*val imm = current.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
//                imm.hideSoftInputFromWindow(current.windowToken, 0)
//                onBackPressedDispatcher.onBackPressed()*/
//            }
//        }

// `mainConstraintLayout` is the problem creator
        /*binding.mainConstraintLayout.setOnClickListener {
        val current = currentFocus
            if (current is EditText) {
                //binding.root.requestFocus()
                val imm = it.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(it.windowToken, 0)
            }
        }*/

        // using `isKeyboardVisible`
        // Works but when mainConstraintLayout does not have `android:focusableInTouchMode="true"`
        /*binding.mainConstraintLayout.setOnClickListener {
            if (isKeyboardVisible) {
                binding.root.requestFocus()
                val imm = it.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(it.windowToken, 0)
            }
        }*/


        /*binding.root.setOnTouchListener { view, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                // detect touch
                view.requestFocus()
                val imm = view.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(view.windowToken, 0)
            }
            false
        }*/




// This works, but not safe across devices because of incorrect token(Root Layout’s token)
        /*binding.root.setOnClickListener {
            binding.root.requestFocus()
            val imm = it.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(it.windowToken, 0)
        }*/

// This works, and is a safe approach for predictable behavior across devices because of correct token(EditText’s)
        binding.root.setOnClickListener {
            val current = currentFocus
            if (current is EditText) {
                //binding.root.requestFocus()
                val imm = current.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(current.windowToken, 0)
                current.clearFocus()
            }
        }


// Works even with a ScrollView as the root layout
        /*binding.main.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                val current = currentFocus
                if (current is EditText) {
                    current.clearFocus()

                    val imm = current.context
                        .getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager

                    imm.hideSoftInputFromWindow(current.windowToken, 0)
                }
            }
            false
        }*/

        /*binding.root.setOnTouchListener { view, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                // detect touch
                view.requestFocus()
                val imm = view.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(view.windowToken, 0)
            }
            false
        }*/



        onBackPressedDispatcher.addCallback(this) {
            //backPressed = true
            val current = currentFocus

            if (current is EditText) {
                // Clear focus to stop cursor blinking
                binding.root.requestFocus()
                //binding.main.requestFocus()
                //binding.main.clearFocus()
                //current.clearFocus()

                val imm = current.context.getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(current.windowToken, 0)
                return@addCallback
            }

            // Disable this callback and trigger default back behavior
            isEnabled = false
            onBackPressedDispatcher.onBackPressed()
        }

        /*onBackPressedDispatcher.addCallback(this) {

            val rootInsets = ViewCompat.getRootWindowInsets(window.decorView)

            val keyboardVisible =
                rootInsets?.isVisible(WindowInsetsCompat.Type.ime()) == true

            if (keyboardVisible) {

                currentFocus?.clearFocus()

                val imm = getSystemService(Context.INPUT_METHOD_SERVICE)
                        as InputMethodManager

                imm.hideSoftInputFromWindow(window.decorView.windowToken, 0)

                return@addCallback
            }

            isEnabled = false
            onBackPressedDispatcher.onBackPressed()
        }*/

        /*onBackPressedDispatcher.addCallback(this) {

            val imm = getSystemService(Context.INPUT_METHOD_SERVICE)
                    as InputMethodManager

            val keyboardVisible =
                ViewCompat.getRootWindowInsets(window.decorView)
                    ?.isVisible(WindowInsetsCompat.Type.ime()) == true

            if (keyboardVisible) {

                // currentFocus?.clearFocus()

                imm.hideSoftInputFromWindow(
                    window.decorView.windowToken,
                    0
                )

            } else {

                finish()
            }
        }*/


        // onKeyPreIme() for custom EditText
        /*@SuppressLint("AppCompatCustomView")
        object : EditText(this) {
            override fun onKeyPreIme(keyCode: Int, event: KeyEvent?): Boolean {
                if (keyCode == KeyEvent.KEYCODE_BACK && event?.getAction() == KeyEvent.ACTION_UP) {
                    // Clear focus when back button is pressed while keyboard is up
                    this.clearFocus()
                }
                return super.onKeyPreIme(keyCode, event)
            }
        }*/
    }

    /*fun handleKeyboardPressImpl() {
            object : View(this) {
                override fun onKeyPreIme(keyCode: Int, event: KeyEvent?): Boolean {
                    if (keyCode == KeyEvent.KEYCODE_BACK && event?.getAction() == KeyEvent.ACTION_UP) {
                        // Clear focus when back button is pressed while keyboard is up
                        this.clearFocus()
                    }
                    return super.onKeyPreIme(keyCode, event)
                }
            }
        }*/


    // Best approach, also used in production apps
    /*override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        if (currentFocus is EditText) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            currentFocus?.let {
                it.clearFocus()
                //it.requestFocus()
                imm.hideSoftInputFromWindow(it.windowToken, 0)
            }
        }
        return super.dispatchTouchEvent(ev)
    }*/

    /*override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        if (ev.action == MotionEvent.ACTION_DOWN) {
            if (currentFocus is EditText) {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                currentFocus?.let {
                    it.clearFocus()
                    //it.requestFocus()
                    imm.hideSoftInputFromWindow(it.windowToken, 0)
                }
            }
        }
        return super.dispatchTouchEvent(ev)
    }*/

    /*override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        if (ev.action == MotionEvent.ACTION_DOWN) {
            val view = currentFocus

            if (view is EditText) {
                val rect = Rect()
                view.getGlobalVisibleRect(rect)

                if (!rect.contains(ev.rawX.toInt(), ev.rawY.toInt())) {
                    view.clearFocus()

                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(view.windowToken, 0)
                }
            }
        }
        return super.dispatchTouchEvent(ev)
    }*/

    /*override fun dispatchTouchEvent(ev: MotionEvent): Boolean {

        if (ev.action == MotionEvent.ACTION_DOWN) {

            val view = currentFocus

            if (view is EditText) {

                val rect = Rect()
                view.getGlobalVisibleRect(rect)

                // 👇 Only when touching OUTSIDE EditText
                if (!rect.contains(ev.rawX.toInt(), ev.rawY.toInt())) {

                    view.clearFocus()

                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE)
                            as InputMethodManager

                    imm.hideSoftInputFromWindow(view.windowToken, 0)
                }
            }
        }

        return super.dispatchTouchEvent(ev)
    }*/

    /*override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
        Log.d(TAG, "dispatchTouchEvent: called")
            val v = currentFocus
            if (v is EditText) {
                val outRect = Rect()
                v.getGlobalVisibleRect(outRect)

                // Define the margin for back gestures (e.g., 40dp)
                val gestureMargin = TypedValue.applyDimension(
                    TypedValue.COMPLEX_UNIT_DIP, 40f, resources.displayMetrics
                )

                // Check if touch is NOT within the gesture margin and NOT on the EditText
                val isOutsideEditText = !outRect.contains(event.rawX.toInt(), event.rawY.toInt())
                val isNotNearEdge = event.rawX > gestureMargin && event.rawX < (resources.displayMetrics.widthPixels - gestureMargin)

                if (isOutsideEditText && isNotNearEdge) {
                    v.clearFocus()
                    //binding.root.requestFocus()
                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(v.windowToken, 0)
                }
            }
        }
        return super.dispatchTouchEvent(event)
    }*/

    /*override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        Log.d(TAG, "dispatchTouchEvent: $backPressed")
        if (!backPressed) {
            if (event.action == MotionEvent.ACTION_DOWN) {
                Log.d(TAG, "dispatchTouchEvent: called")
                val v = currentFocus

                if (v is EditText) {
                    v.clearFocus()
                    //binding.root.requestFocus()
                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(v.windowToken, 0)

                }
            }

        }
        return super.dispatchTouchEvent(event)
    }*/






    private fun setAddTextChangedListeners() {
        binding.etRiceWeight.addTextChangedListener {
            calculateNutrients("Rice", it)
            calculateTotalNutrients()
        }

        binding.etRotiWeight.addTextChangedListener {
            calculateNutrients("Roti", it)
            calculateTotalNutrients()
        }

        binding.etDalWeight.addTextChangedListener {
            calculateNutrients("Dal", it)
            calculateTotalNutrients()
        }

        binding.etVegetablesWeight.addTextChangedListener {
            calculateNutrients("Vegetables", it)
            calculateTotalNutrients()
        }

        binding.etChanaWeight.addTextChangedListener {
            calculateNutrients("Chana", it)
            calculateTotalNutrients()
        }

        binding.etPeanutWeight.addTextChangedListener {
            calculateNutrients("Peanut", it)
            calculateTotalNutrients()
        }

        binding.etSoyaChunksWeight.addTextChangedListener {
            calculateNutrients("SoyaChunks", it)
            calculateTotalNutrients()
        }

        binding.etEggWeight.addTextChangedListener {
            calculateNutrients("Egg", it)
            calculateTotalNutrients()
        }

        binding.etBananaWeight.addTextChangedListener {
            calculateNutrients("Banana", it)
            calculateTotalNutrients()
        }

        binding.etOilWeight.addTextChangedListener {
            calculateNutrients("Oil", it)
            calculateTotalNutrients()
        }
    }


    data class Food(
        val name: String,
        var weight: Double = 0.0,
        var carbs: Double = 0.0,
        var fat: Double = 0.0,
        var protein: Double = 0.0,
        var calories: Double =0.0
    )

    val rice = Food("Rice")
    val roti = Food("Roti")
    val dal = Food("Dal")
    val vegetables = Food("Vegetables")
    val chana = Food("Chana")
    val peanut = Food("Peanut")
    val soyaChunks = Food("SoyaChunks")
    val egg = Food("Egg")
    val banana = Food("Banana")
    val oil = Food("Oil")

    val foodList = listOf<Food>(rice, roti, dal, vegetables, chana, peanut, soyaChunks, egg, banana, oil)

    fun decimalPlaceFormatter(decimalNumber: Double) : String = "%.2f".format(decimalNumber)  //val decimalPlace = "%.2f"

    fun calculateNutrients(foodName: String, quantity: Editable?) {
        val weight = quantity.toString().toDoubleOrNull() ?: 0.0
        when(foodName) {
            "Rice" -> {
                rice.weight = weight
                rice.carbs = weight * 0.78
                rice.fat = weight * 0.006
                rice.protein = weight * 0.07
                rice.calories = weight * 3.5

                binding.tvRiceCarbs.text = decimalPlaceFormatter(rice.carbs)
                binding.tvRiceFat.text = decimalPlaceFormatter(rice.fat)
                binding.tvRiceProtein.text = decimalPlaceFormatter(rice.protein)
                binding.tvRiceCalories.text = decimalPlaceFormatter(rice.calories)
            }
            "Roti" -> {
                // Rotis will be in Numbers not in weight
                val rotiCount = weight

                roti.weight = rotiCount
                roti.carbs = rotiCount * 21
                roti.fat = rotiCount * 0.5
                roti.protein = rotiCount * 3.5
                roti.calories = rotiCount * 100

                binding.tvRotiCarbs.text = decimalPlaceFormatter(roti.carbs)
                binding.tvRotiFat.text = decimalPlaceFormatter(roti.fat)
                binding.tvRotiProtein.text = decimalPlaceFormatter(roti.protein)
                binding.tvRotiCalories.text = decimalPlaceFormatter(roti.calories)
            }
            "Dal" -> {
                dal.weight = weight
                dal.carbs = weight * 0.60
                dal.fat = weight * 0.01
                dal.protein = weight * 0.24
                dal.calories = weight * 3.5

                binding.tvDalCarbs.text = decimalPlaceFormatter(dal.carbs)
                binding.tvDalFat.text = decimalPlaceFormatter(dal.fat)
                binding.tvDalProtein.text = decimalPlaceFormatter(dal.protein)
                binding.tvDalCalories.text = decimalPlaceFormatter(dal.calories)
            }
            "Vegetables" -> {
                vegetables.weight = weight
                vegetables.carbs = weight * 0.10
                vegetables.fat = weight * 0.03
                vegetables.protein = weight * 0.015
                vegetables.calories = weight * 1

                binding.tvVegetablesCarbs.text = decimalPlaceFormatter(vegetables.carbs)
                binding.tvVegetablesFat.text = decimalPlaceFormatter(vegetables.fat)
                binding.tvVegetablesProtein.text = decimalPlaceFormatter(vegetables.protein)
                binding.tvVegetablesCalories.text = decimalPlaceFormatter(vegetables.calories)
            }
            "Chana" -> {
                chana.weight = weight
                chana.carbs = weight * 0.60
                chana.fat = weight * 0.05
                chana.protein = weight * 0.20
                chana.calories = weight * 3.6

                binding.tvChanaCarbs.text = decimalPlaceFormatter(chana.carbs)
                binding.tvChanaFat.text = decimalPlaceFormatter(chana.fat)
                binding.tvChanaProtein.text = decimalPlaceFormatter(chana.protein)
                binding.tvChanaCalories.text = decimalPlaceFormatter(chana.calories)
            }
            "Peanut" -> {
                peanut.weight = weight
                peanut.carbs = weight * 0.16
                peanut.fat = weight * 0.49
                peanut.protein = weight * 0.25
                peanut.calories = weight * 5.9

                binding.tvPeanutCarbs.text = decimalPlaceFormatter(peanut.carbs)
                binding.tvPeanutFat.text = decimalPlaceFormatter(peanut.fat)
                binding.tvPeanutProtein.text = decimalPlaceFormatter(peanut.protein)
                binding.tvPeanutCalories.text = decimalPlaceFormatter(peanut.calories)
            }
            "SoyaChunks" -> {
                soyaChunks.weight = weight
                soyaChunks.carbs = weight * 0.30
                soyaChunks.fat = weight * 0.005
                soyaChunks.protein = weight * 0.52
                soyaChunks.calories = weight * 3.4

                binding.tvSoyaChunksCarbs.text = decimalPlaceFormatter(soyaChunks.carbs)
                binding.tvSoyaChunksFat.text = decimalPlaceFormatter(soyaChunks.fat)
                binding.tvSoyaChunksProtein.text = decimalPlaceFormatter(soyaChunks.protein)
                binding.tvSoyaChunksCalories.text = decimalPlaceFormatter(soyaChunks.calories)
            }
            "Egg" -> {
                // Eggs in Numbers not in weight
                val eggCount = weight

                egg.weight = eggCount
                egg.carbs = eggCount * 0.5
                egg.fat = eggCount * 5
                egg.protein = eggCount * 6
                egg.calories = eggCount * 70

                binding.tvEggCarbs.text = decimalPlaceFormatter(egg.carbs)
                binding.tvEggFat.text = decimalPlaceFormatter(egg.fat)
                binding.tvEggProtein.text = decimalPlaceFormatter(egg.protein)
                binding.tvEggCalories.text = decimalPlaceFormatter(egg.calories)
            }
            "Banana" -> {
                // Banana in Numbers not in weight
                val bananaCount = weight

                banana.weight = bananaCount
                banana.carbs = bananaCount * 26
                banana.fat = bananaCount * 0.3
                banana.protein = bananaCount * 1.2
                banana.calories = bananaCount * 110

                binding.tvBananaCarbs.text = decimalPlaceFormatter(banana.carbs)
                binding.tvBananaFat.text = decimalPlaceFormatter(banana.fat)
                binding.tvBananaProtein.text = decimalPlaceFormatter(banana.protein)
                binding.tvBananaCalories.text = decimalPlaceFormatter(banana.calories)
            }
            "Oil" -> {
                oil.weight = weight
                oil.carbs = weight * 0
                oil.fat = weight * 1
                oil.protein = weight * 0
                oil.calories = weight * 9

                binding.tvOilCarbs.text = decimalPlaceFormatter(oil.carbs)
                binding.tvOilFat.text = decimalPlaceFormatter(oil.fat)
                binding.tvOilProtein.text = decimalPlaceFormatter(oil.protein)
                binding.tvOilCalories.text = decimalPlaceFormatter(oil.calories)
            }
        }
    }

    // finding all the view each time might be expensive
    /*fun calculateTotalNutrients() {

            val foodWeightViewList = listOf(binding.etRiceWeight, binding.etRotiWeight,
                binding.etDalWeight, binding.etVegetablesWeight, binding.etChanaWeight, binding.etPeanutWeight,
                binding.etSoyaChunksWeight, binding.etEggWeight, binding.etBananaWeight, binding.etOilWeight)

            var totalWeight = 0.0
            foodWeightViewList.forEach { totalWeight += (it.text.toString().toDoubleOrNull() ?: 0.0) }
            binding.tvTotalWeight.text = totalWeight.toString()
        }*/

    // All the calculations will happen each time
    fun calculateTotalNutrients(/*food: Food? = null*/) {
        /*binding.tvTotalWeight.text = (rice.weight + roti.weight + dal.weight
                + vegetables.weight + chana.weight + peanut.weight + soyaChunks.weight
                + egg.weight + banana.weight + oil.weight).toString()

        binding.tvTotalCalories.text = (rice.calories + roti.calories + dal.calories
                + vegetables.calories + chana.calories + peanut.calories + soyaChunks.calories
                + egg.calories + banana.calories + oil.calories).toString()*/

        var totalWeight = 0.0
        var totalCarbs = 0.0
        var totalFat = 0.0
        var totalProtein = 0.0
        var totalCalories = 0.0

        foodList.forEach { food ->
            totalWeight += food.weight
            totalCarbs += food.carbs
            totalFat += food.fat
            totalProtein += food.protein
            totalCalories += food.calories
        }

        binding.tvTotalWeight.text = decimalPlaceFormatter(totalWeight)
        binding.tvTotalCarbs.text = decimalPlaceFormatter(totalCarbs)
        binding.tvTotalFat.text = decimalPlaceFormatter(totalFat)
        binding.tvTotalProtein.text = decimalPlaceFormatter(totalProtein)
        binding.tvTotalCalories.text = decimalPlaceFormatter(totalCalories)
    }
}