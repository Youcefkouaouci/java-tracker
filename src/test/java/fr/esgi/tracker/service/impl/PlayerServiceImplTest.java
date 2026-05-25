package fr.esgi.tracker.service.impl;

import fr.esgi.tracker.business.Note;
import javafx.scene.media.AudioClip;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

/**
 * Classe de test pour PlayerServiceImpl, utilisant Mockito.
 */
@ExtendWith(MockitoExtension.class)
class PlayerServiceImplTest {

    @Mock
    private AudioClip audioClipMock;

    @Test
    void testPlayCallsAudioClipPlay() {
        PlayerServiceImpl playerServiceSpy = spy(new PlayerServiceImpl());
        doReturn(audioClipMock).when(playerServiceSpy).createAudioClip(anyString());

        Note note = new Note("C2.wav");

        // ACT
        playerServiceSpy.play(note);

        // ASSERT
        verify(audioClipMock, times(1)).play();
    }

    @Test
    void testPlayDoesNothingIfNoteIsInvalid() {
        // ARRANGE
        PlayerServiceImpl playerServiceSpy = spy(new PlayerServiceImpl());
        Note invalidNote = new Note(null);

        // ACT
        playerServiceSpy.play(invalidNote);

        // ASSERT
        verify(audioClipMock, never()).play();
    }
}