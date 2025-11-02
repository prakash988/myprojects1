/*
  Generates the default valueLevel/Context data

  (c) 2022 Baader Computer, Roman Kunovsky
*/

insert into LPL_VALUE_LEVEL (
  VALUE_LEVEL_ID,
  CUSTOMER_CATEGORY_ID,
  CAR_MODEL_ID)
values (
  1496,
  null,
  null
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51496,
  1496,
  'P'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51497,
  1496,
  'D'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51498,
  1496,
  'M'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51499,
  1496,
  'Y'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51500,
  1496,
  'Z'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51501,
  1496,
  'S'
);

insert into LPL_VALUE_CONTEXT (
  VALUE_CONTEXT_ID,
  VALUE_LEVEL_ID,
  VALUE_CONTEXT_TYPE
)
values (
  51502,
  1496,
  'B'
);


commit;




