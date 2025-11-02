/**
 * //TODO Remove pernamently when lib.Sencha.bc.common 7.2.5
 *
 * @author petr.darbujan
 * @since 12.01.2022
 */
Ext.define('PSAFS.overrides.FieldBase', {
	override: 'Ext.form.field.Base',

	/**
	 * @cfg {String} bindOn tells the publishing process to override the default implementation of binding.
	 * - `invalid` publishes its state only in case the field is invalid
	 * - `valid` (default) publishes only valid values
	 * - `both` publishes in both the valid and the invalid case
	 */
	bindOn: undefined,

	/**
	 * @readonly
	 * @property
	 */
	valid: true,

	publishes: { valid: 1 },

	getCensorableEl: function () {
		return this.inputEl;
	},

	publishValue: function () {

		var me = this,
			errLen = me.getErrors().length;

		if (me.rendered && me.bindOn === 'both' || me.bindOn === 'invalid' && errLen || !errLen || this.metadata && this.metadata.dataType == 'String') {
			me.publishState('value', me.getValue());
		} else if (me.bindOn !== 'invalid' && errLen) {
			me.publishState('value', null);
		}
	},

	markInvalid: function () {
		this.callParent(arguments);
		this.publishState('valid', this.valid = false);
	},

	clearInvalid: function () {
		this.callParent(arguments);
		this.publishState('valid', this.valid = true);
	}
});