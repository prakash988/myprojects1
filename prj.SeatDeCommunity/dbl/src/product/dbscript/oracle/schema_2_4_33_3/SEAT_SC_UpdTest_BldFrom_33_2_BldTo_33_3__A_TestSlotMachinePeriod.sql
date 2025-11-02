/*
  Updates slot machine  (for testing)

  (c) 2017 Baader Computer, Simon Kohout
*/

insert into DSC_LOTTERY_PERIOD (
  LOTTERY_PERIOD_ID,
  LOTTERY_ID,
  ACTIVE,
  VALID_SINCE,
  VALID_UNTIL,
  NO_PRIZE_COUNT
)
values (
  302,
  3,
  0,
  to_date('2017-09-07 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-10-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  500
);

  insert into DSC_SLOT_MACHINE_INFO (
    SLOT_MACHINE_INFO_ID,
    TOP_LINE,
    TITLE,
    DESCRIPTION,
    BACKGROUND_COLOR_CODE
  )
  values (
    302,
    'GEWINNZEITRAUM: 04. – 06.09.2017',
    'Letzter Aufruf für den Flug nach Ibiza!',
    'START WINNING ist beendet und Sie sind noch nicht unter den Gewinnern? Mit Ihren Coins und etwas Glück können Sie noch Last Minute einchecken und vom 22. – 24.09.2017 auf Ibiza dabei sein. Starten Sie die Walzen, Ihr Ticket ist nur noch einen Klick entfernt – wir wünschen Ihnen ein glückliches Händchen!',
    '#ffffff'
  );

  insert into DSC_SLOT_MACHINE_PERIOD (
    LOTTERY_PERIOD_ID,
    SLOT_MACHINE_INFO_ID,
    SLOT_MACHINE_MODE,
    COINS_PER_ATTEMPT,
    MINIMAL_COINS_FOR_WIN,
    MINIMAL_NO_WINNING_DRAWS,
    EXTRA_COINS_PER_EXTRA_ATTEMPT
  )
  values (
    302,
    302,
    'S',
    1,
    0,
    0,
    1
  );
  
  commit;