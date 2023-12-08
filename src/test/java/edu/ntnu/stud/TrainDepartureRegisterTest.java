package edu.ntnu.stud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.DateTimeException;
import java.time.LocalTime;

public class TrainDepartureRegisterTest {
  
  private ValidityManager validityManager;
  
  @BeforeEach
  void setUp() {
    validityManager = new ValidityManager();
    
  }
  @Nested
  @DisplayName("Initialization")
  class Initialization {
    
    private TrainDepartureRegister trainDepartureRegister;
    
    @Test
    @DisplayName("Test valid train departure initialization")
    void testValidTrainDepartureInitialization() {
      trainDepartureRegister = new TrainDepartureRegister(LocalTime.of(0, 0),
          validityManager);
      assertEquals(LocalTime.of(0, 0), trainDepartureRegister.getTime());
      assertNotNull(validityManager);
    }
    
    @Test
    @DisplayName("Test train departure register initialization with invalid time parameter")
    void testInvalidTimeInitialization() {
      try {
        trainDepartureRegister = new TrainDepartureRegister(LocalTime.of(-1, 0),
            validityManager);
        fail("TrainDepartureRegister initialization with invalid time parameter not implemented correctly, "
            + "should throw exception");
      } catch (DateTimeException e) {
        assertEquals("Invalid value for HourOfDay (valid values 0 - 23): -1", e.getMessage());
      }
    }
  }
  
  @Nested
  @DisplayName("Getter methods")
  class GetterMethods {
    
    private TrainDepartureRegister trainDepartureRegister;
    
    @BeforeEach
    void setUp() {
      trainDepartureRegister = new TrainDepartureRegister(LocalTime.of(0, 0),
          validityManager);
    }
    
    @Test
    @DisplayName("Test getTrainDepartures() while empty")
    void testGetTrainDeparturesWhileEmpty() {
      assertNull(trainDepartureRegister.getTrainDepartures());
    }
    
    @Test
    @DisplayName("Test getTrainDepartures() while not empty")
    void testGetTrainDeparturesWhileNotEmpty() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      
      assertEquals(1, trainDepartureRegister.getTrainDepartures().size());
    }
    
    @Test
    @DisplayName("Test getTime()")
    void testGetTime() {
      assertEquals(LocalTime.of(0, 0), trainDepartureRegister.getTime());
    }
    
    @Test
    @DisplayName("Test getTrainDepartureFromNumber() with valid train number")
    void testGetTrainDepartureFromNumberWithValidTrainNumber() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      
      assertEquals(113, trainDepartureRegister.getTrainDepartureFromNumber(113).getTrainNumber());
    }
    
    @Test
    @DisplayName("Test getTrainDepartureFromNumber() with invalid train number")
    void testGetTrainDepartureFromNumberWithInvalidTrainNumber() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        trainDepartureRegister.getTrainDepartureFromNumber(114);
        
        fail("getTrainDepartureFromNumber() not implemented with invalid train number correctly, "
            + "should throw exception");
      } catch (Exception e) {
        assertEquals("Train with number 114 does not exist", e.getMessage());
      }
    }
  }
  
  @Nested
  @DisplayName("Mutator methods")
  class MutatorMethods {
    
    private TrainDepartureRegister trainDepartureRegister;
    @BeforeEach
    void setUp() {
      trainDepartureRegister = new TrainDepartureRegister(LocalTime.of(0, 0), validityManager);
    }
    
    @Test
    @DisplayName("Test setTime() with valid time")
    void testSetTimeWithValidTime() {
      trainDepartureRegister.setTime(LocalTime.of(10, 30));
      
      assertEquals(LocalTime.of(10, 30), trainDepartureRegister.getTime());
    }
    
    @Test
    @DisplayName("Test setTime() with invalid time")
    void testSetTimeWithInvalidTime() {
      try {
        trainDepartureRegister.setTime(LocalTime.of(-1, 0));
        
        fail("setTime() with invalid time not implemented correctly, should throw exception");
      } catch (DateTimeException e) {
        assertEquals("Invalid value for HourOfDay (valid values 0 - 23): -1", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with valid parameters")
    void testAddTrainDepartureWithValidParameters() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      
      assertEquals(113, trainDepartureRegister.getTrainDepartureFromNumber(113).getTrainNumber());
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid train number parameter")
    void testAddTrainDepartureWithInvalidTrainNumberParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(-113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid train number parameter not implemented correctly, should throw exception");
      } catch (IllegalArgumentException e) {
          assertEquals("Train number cannot be less than or equal to 0", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid destination parameter")
    void testAddTrainDepartureWithInvalidDestinationParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "", TrainLines.L1,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid destination parameter not implemented correctly, "
            + "should throw illegal argument exception");
      } catch (IllegalArgumentException e) {
          assertEquals("Destination cannot be null or blank", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid parameter")
    void testAddTrainDepartureWithInvalidLineParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", null,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid line parameter not implemented correctly, "
            + "should throw illegal argument exception");
      } catch (IllegalArgumentException e) {
        assertEquals("Line cannot be null", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid track parameter")
    void testAddTrainDepartureWithInvalidTrackParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            -5, LocalTime.of(10, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid track parameter not implemented correctly, "
            + "should throw illegal argument exception");
      } catch (IllegalArgumentException e) {
        assertEquals("Invalid track number: -5", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid departure time parameter")
    void testAddTrainDepartureWithInvalidDepartureTimeParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(30, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid departure time parameter not implemented correctly, "
            + "should throw date time exception");
      } catch (DateTimeException e) {
        assertEquals("Invalid value for HourOfDay (valid values 0 - 23): 30", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test addTrainDeparture() with invalid delay parameter")
    void testAddTrainDepartureWithInvalidDelayParameter() {
      try {
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(-10, 30), LocalTime.of(0, 0));
        
        fail("addTrainDeparture() with invalid departure time parameter not implemented correctly, "
            + "should throw date time exception");
      } catch (DateTimeException e) {
        assertEquals("Invalid value for HourOfDay (valid values 0 - 23): -10", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test sortTrainDeparturesByDepartureTime()")
    void testSortTrainDeparturesByDepartureTime() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      trainDepartureRegister.addTrainDeparture(114, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 0), LocalTime.of(0, 0));
      trainDepartureRegister.addTrainDeparture(115, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 15), LocalTime.of(0, 0));
      
      trainDepartureRegister.sortTrainDeparturesByDepartureTime();
      
      assertEquals(114, trainDepartureRegister.getTrainDepartures().entrySet().iterator().next()
          .getValue().getTrainNumber());
    }
    
    @Test
    @DisplayName("Test sortTrainDeparturesByDepartureTime() with empty train departure register")
    void testSortTrainDeparturesByDepartureTimeWithEmptyTrainDepartureRegister() {
      trainDepartureRegister.sortTrainDeparturesByDepartureTime();
      
      assertNull(trainDepartureRegister.getTrainDepartures());
    }
    
    @Test
    @DisplayName("Test removeDepartedTrains()")
    void testRemoveDepartedTrains() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      trainDepartureRegister.addTrainDeparture(114, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 0), LocalTime.of(0, 0));
      trainDepartureRegister.addTrainDeparture(115, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 15), LocalTime.of(0, 0));
      
      trainDepartureRegister.setTime(LocalTime.of(10, 10));
      
      assertEquals(2, trainDepartureRegister.getTrainDepartures().size());
    }
    
    @Test
    @DisplayName("Test updateDelay() with valid parameters")
    void testUpdateDelayWithValidParameters() {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      
      trainDepartureRegister.updateDelay(LocalTime.of(0, 30), 113);
      
      assertEquals(LocalTime.of(11, 0), trainDepartureRegister.getTrainDepartureFromNumber(113)
          .getDelayedDepartureTime());
    }
    
    @Test
    @DisplayName("Test updateDelay() with invalid delay parameter")
    void testUpdateDelayWithInvalidDelayParameter() {
      try{
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        trainDepartureRegister.updateDelay(LocalTime.of(0, 90), 113);
        fail("updateDelay() with invalid delay parameter not implemented correctly, "
            + "should throw date time exception");
      } catch (DateTimeException e) {
        assertEquals("Invalid value for MinuteOfHour (valid values 0 - 59): 90", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test updateDelay() with too large delay parameter")
    void testUpdateDelayWithTooLargeDelayParameter() {
      try{
        trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
            0, LocalTime.of(10, 30), LocalTime.of(0, 0));
        trainDepartureRegister.updateDelay(LocalTime.of(23, 59), 113);
        
        fail("updateDelay() with invalid delay parameter not implemented correctly, "
            + "should illegal argument exception");
      } catch (DateTimeException e) {
        assertEquals("The delay 23:59 cannot make departure time exceed 23:59", e.getMessage());
      }
    }
    
    @Test
    @DisplayName("Test updateDelay() with invalid train number parameter")
    void testUpdateDelayWithInvalidTrainNumberParameter() {
      try {
      trainDepartureRegister.addTrainDeparture(113, "Barcelona", TrainLines.L1,
          0, LocalTime.of(10, 30), LocalTime.of(0, 0));
      trainDepartureRegister.updateDelay(LocalTime.of(3, 59), -113);
      
      fail("updateDelay() with invalid train number parameter not implemented correctly, "
          + "should illegal argument exception");
    } catch (IllegalArgumentException e) {
      assertEquals("Train number cannot be less than or equal to 0", e.getMessage());
      }
    }
  }
  
}
