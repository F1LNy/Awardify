package com.example.Awardify;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import android.app.Application;

import com.example.Awardify.ViewModel.ActorAwardViewModel;


/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class AwardUnitTest {
    private Application testApp;
    private ActorAwardViewModel actorAwardViewModel;


    @Before
    public void setUp(){
        testApp= new Application();
        actorAwardViewModel = new ActorAwardViewModel(testApp);

    }
    @Test
    public void testCreateViewModelAward(){
        assertNotNull("Создается экземляр",actorAwardViewModel);
        assertNotNull("getAwars не пуст",actorAwardViewModel.getAwards());
        assertNotNull("getError не пуст",actorAwardViewModel.getError());
        assertNotNull("getIsLoading не пуст",actorAwardViewModel.getIsLoading());
    }





}
