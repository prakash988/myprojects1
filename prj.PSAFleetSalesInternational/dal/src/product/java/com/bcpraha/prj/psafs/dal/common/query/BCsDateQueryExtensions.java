package com.bcpraha.prj.psafs.dal.common.query;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.querydsl.core.annotations.QueryDelegate;
import com.querydsl.core.types.ConstantImpl;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Ops;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.DateTimeExpression;
import com.querydsl.core.types.dsl.DateTimeOperation;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.SimpleExpression;

/**
 * <p>
 * Title: {@link com.bcpraha.prj.psafs.dal.common.query.BCsDateQueryExtensions}
 * </p>
 * <p>
 * Description: Date Query Extensions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 27.04.2020 7:38
 */
public class BCsDateQueryExtensions {

	/**
	 * @param aField field
	 * @param aValue value
	 * @return predicate equivalent to eq(value) if the value is not null, isNull otherwise
	 */
	@QueryDelegate(Date.class)
	public static Predicate eqOrNull(SimpleExpression<Date> aField, Date aValue) {
		return BCsQueryPredicateUtils.createPredicateOrIsNull(aField, aValue, SimpleExpression::eq);
	}

	/**
	 * @param aField field
	 * @param aValueCollection value collection
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Date.class)
	public static Predicate in(
			SimpleExpression<Date> aField,
			Collection<Date> aValueCollection,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValueCollection, aIncludeAllForEmptyCollection);
	}

	/**
	 * @param aField field
	 * @param aValues values
	 * @param aIncludeAllForEmptyCollection indicator whether to include all results if the collection is empty
	 * @return in predicate
	 */
	@QueryDelegate(Date.class)
	public static Predicate in(
			SimpleExpression<Date> aField,
			Date[] aValues,
			boolean aIncludeAllForEmptyCollection) {
		return BCsQueryPredicateUtils.createInPredicate(aField, aValues, aIncludeAllForEmptyCollection);
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aSeconds value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addSeconds(
			DateTimeExpression<Date> aField,
			Integer aSeconds) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_SECONDS,
				aField,
				ConstantImpl.create(aSeconds));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aSeconds value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addSeconds(
			DateTimeExpression<Date> aField,
			Expression<Integer> aSeconds) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_SECONDS,
				aField,
				aSeconds);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aMinutes value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addMinutes(
			DateTimeExpression<Date> aField,
			Integer aMinutes) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_MINUTES,
				aField,
				ConstantImpl.create(aMinutes));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aMinutes value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addMinutes(
			DateTimeExpression<Date> aField,
			Expression<Integer> aMinutes) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_MINUTES,
				aField,
				aMinutes);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aHours value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addHours(
			DateTimeExpression<Date> aField,
			Integer aHours) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_HOURS,
				aField,
				ConstantImpl.create(aHours));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aHours value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addHours(
			DateTimeExpression<Date> aField,
			Expression<Integer> aHours) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_HOURS,
				aField,
				aHours);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aDays value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addDays(
			DateTimeExpression<Date> aField,
			Integer aDays) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_DAYS,
				aField,
				ConstantImpl.create(aDays));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aDays value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addDays(
			DateTimeExpression<Date> aField,
			Expression<Integer> aDays) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_DAYS,
				aField,
				aDays);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aWeeks value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addWeeks(
			DateTimeExpression<Date> aField,
			Integer aWeeks) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_WEEKS,
				aField,
				ConstantImpl.create(aWeeks));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aWeeks value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addWeeks(
			DateTimeExpression<Date> aField,
			Expression<Integer> aWeeks) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_WEEKS,
				aField,
				aWeeks);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aMonths value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addMonths(
			DateTimeExpression<Date> aField,
			Integer aMonths) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_MONTHS,
				aField,
				ConstantImpl.create(aMonths));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aMonths value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addMonths(
			DateTimeExpression<Date> aField,
			Expression<Integer> aMonths) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_MONTHS,
				aField,
				aMonths);

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aYears value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addYears(
			DateTimeExpression<Date> aField,
			Integer aYears) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_YEARS,
				aField,
				ConstantImpl.create(aYears));

		return dateDateTimeOperation;
	}

	/**
	 * Adds value to date
	 *
	 * @param aField field
	 * @param aYears value to add to the date
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static DateTimeExpression<Date> addYears(
			DateTimeExpression<Date> aField,
			Expression<Integer> aYears) {

		DateTimeOperation<Date> dateDateTimeOperation = Expressions.dateTimeOperation(
				Date.class,
				Ops.DateTimeOps.ADD_YEARS,
				aField,
				aYears);

		return dateDateTimeOperation;
	}

	/**
	 * The "between" operator for the date range
	 *
	 * @param aField the field
	 * @param aRange the date range
	 * @return expression
	 */
	@QueryDelegate(Date.class)
	public static Predicate between(DateTimeExpression<Date> aField, BCcDateRange aRange) {
		return aField.between(aRange.getStartDate(), aRange.getEndDate());
	}

}
