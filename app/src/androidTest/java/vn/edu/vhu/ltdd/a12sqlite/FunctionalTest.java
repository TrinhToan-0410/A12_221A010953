package vn.edu.vhu.ltdd.a12sqlite;
import androidx.test.core.app.ActivityScenario;
import org.junit.Test;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.junit.Assert.*;
public class FunctionalTest {
 @Test public void insertPersistAndDuplicate() {
  String ma="99A"+Long.toString(System.currentTimeMillis()).substring(6);
  android.util.Log.i("A12_TEST_SEED",ma);
  try(ActivityScenario<MainActivity> s=ActivityScenario.launch(MainActivity.class)) {
   onView(withId(R.id.edtMaSv)).perform(typeText(ma),closeSoftKeyboard());
   onView(withId(R.id.edtMaSv)).check(matches(withText(ma)));
   onView(withId(R.id.edtHoTen)).perform(replaceText("Kiem thu A12"),closeSoftKeyboard());
   onView(withId(R.id.edtLop)).perform(replaceText("LAB_TEST"),closeSoftKeyboard());
   onView(withId(R.id.edtDiem)).perform(replaceText("8.5"),closeSoftKeyboard());
   onView(withId(R.id.btnThem)).perform(click());
   s.recreate();
   onView(withId(R.id.edtLop)).check(matches(withText("LAB_TEST")));
   s.onActivity(a->{SinhVienDao dao=new SinhVienDao(a);try{assertTrue(dao.layTatCa().stream().anyMatch(v->v.getMaSv().equals(ma)&&v.getDiem()==8.5));}finally{dao.dong();}});
  }
  try(ActivityScenario<MainActivity> s=ActivityScenario.launch(MainActivity.class)) {
   onView(withId(R.id.edtMaSv)).perform(replaceText(ma),closeSoftKeyboard());
   onView(withId(R.id.edtHoTen)).perform(replaceText("Trung ma"),closeSoftKeyboard());
   onView(withId(R.id.edtDiem)).perform(replaceText("8.5"),closeSoftKeyboard());
   onView(withId(R.id.btnThem)).perform(click());
   onView(withId(R.id.edtMaSv)).check(matches(hasErrorText("MSSV này đã tồn tại trong CSDL")));
  }
 }
}
