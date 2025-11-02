/**
 * Filter Field for BCiCarModelAttributeCellValueOTO datatype
 *
 * @author bretislav.kindl
 * @since 10.06.2024
 */
Ext.define('PSAFS.component.admin.model.FilterCarModelAttributeField', {
	extend: 'BC.component.grid.FilterTextField',
	alias: 'widget.psafsFilterCarModelAttributeField',

	config: {
		/**
		 * @type {String}
		 * @cfg {String} operator - Operator of this filter field
		 */
		operator: '',

		/**
		 * Comparator
		 * @param {PSAFS.admin.CarModelAttributeCellValueOTO} record
		 * @returns {boolean}
		 */
		filterFn: function (record) {
			const me = this,
				fieldValue = record.get(me.getProperty()),
				testedValue = me.getValue();
			if (Ext.isEmpty(fieldValue) || Ext.isEmpty(testedValue)) {
				return false;
			}
			return fieldValue.value.startsWith(testedValue.value);
		}
	},

	/**
	 * @type {String}
	 * @cfg {String} dataType - REQUIRED - data type of this filter field
	 */
	dataType: "BCiCarModelAttributeCellValueOTO",

	/**
	 * @type {String/RegExp}
	 * @cfg {String/RegExp} [operatorRegex] - The formula for operator matching
	 */
	operatorRegex: '<>|=',

	invalidOperatorText: BC.i18n.text.common.form.filterNumberField.operator.TEXT,

	hideTrigger: true,

	/**
	 * @inheritDoc
	 */
	initComponent: function () {

		var me = this;

		me.callParent(arguments);
	},

	/**
	 * @inheritDoc
	 */
	getErrors: function (value) {

		var me = this;

		var errors = me.callParent([value || '']),
			operator = me.getOperator(),
			testOperator = new RegExp('^(' + me.operatorRegex + ')$');

		if (operator.length > 0 && operator !== BC.EnumMetadata.comparisonOperator.constants.IS_NULL.name) {

			if (!testOperator.test(operator)) {
				errors.push(Ext.String.format(me.invalidOperatorText, operator));
			} else if (!value) {
				errors.push(me.blankText);
			}
		}

		return errors;
	},

	/**
	 * @inheritDoc
	 */
	rawToValue: function (rawValue) {
		var value = this.callParent([rawValue]);
		if (Ext.isEmpty(value)) {
			return '';
		}
		if (this.getOperator() === '<>') {
			value = {
				value: value,
				included: false
			}
		} else {
			value = {
				value: value,
				included: true
			}
		}
		return value;
	},

	/**
	 * @inheritDoc
	 */
	valueToRaw: function (value) {

		if (Ext.isEmpty(value)) {
			return '';
		}

		var me = this,
			operator = me.getOperator();

		if (operator === BC.EnumMetadata.comparisonOperator.constants.EQUALS.name) {
			return '=' + this.callParent([value]);
		}

		return operator + this.callParent([value]);
	},

	/**
	 * @inheritDoc
	 */
	processRawValue: function (value) {

		var me = this,
			operator = me.getOperator(),
			val = String(value),
			cComparisonOperator = BC.EnumMetadata.comparisonOperator.constants,
			// Save result when operator value is 'IS_NULL' for later (IS_NULL operator is set and unset directly so parsing isn't needed)
			isStartOperatorNull = operator === cComparisonOperator.IS_NULL.name;

		const operatorRegex = new RegExp('^(' + me.operatorRegex + ')');
		if (!isStartOperatorNull) {
			var operatorExecArrayOutput = operatorRegex.exec(value);
			if (Ext.isEmpty(operatorExecArrayOutput)) {
				me.setOperator('');
			} else {
				me.setOperator(operatorRegex.exec(value)[0]);
			}
		}
		val = value.replace(operatorRegex, '');

		return Ext.valueFrom(val, '');
	},

	/**
	 * @inheritDoc
	 */
	getSubmitValue: function () {
		return this.getValue();
	}
});