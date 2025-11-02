/**
 * SmartDateField
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.component.form.datefield.SmartDateField', {
	extend: 'BC.component.form.DateField',
	alias: 'widget.psafsSmartDateField',

	requires: [
		'BC.i18n',
		'BC.utils.ComponentConstants'
	],

	format: BC.utils.ComponentConstants.dateFormat.dateOnly,
	altFormats: 'd/m|j/n|d.m.|j.n.|d.m.Y|d.m. Y|j.n.Y|j.n. Y|' + BC.utils.ComponentConstants.dateFormat.dateTime,
	invalidText: BC.i18n.text.date.msg.INVALIDFORMAT,
	hideTrigger: true,

	/**
	 * Display date in the restricted format if input does not match
	 * {@link BC.CmpConst.dateFormat.dateOnly}
	 *
	 * @cfg {String}
	 */
	restrictedFormat: 'd.m.',

	/**
	 *
	 * @cfg {Number} defaultServerYear the default year for incomplete Date
	 */
	defaultServerYear: 1900,

	/**
	 * @override
	 */
	rawToValue: function (value) {
		var parsedDate = this.callParent([value]);

		if (Ext.isDate(parsedDate)) {
			var now = new Date();

			if (parsedDate.getFullYear() === now.getFullYear()) {
				parsedDate.setFullYear(this.defaultServerYear);
			}
		}
		return parsedDate;
	},

	/**
	 * @override
	 */
	valueToRaw: function (value) {
		var valueToRaw = '';

		if (!Ext.isEmpty(value)) {
			var date = this.parseDate(value),
				now = new Date(),
				currentYear = now.getFullYear(),
				inputYear = date.getFullYear();

			if (!Ext.isDate(date)) {
				var rawValue = this.getRawValue();
				return Ext.isEmpty(rawValue) ? this.callParent([value]) : rawValue;
			}

			if (inputYear === this.defaultServerYear) {
				valueToRaw = Ext.Date.format(date, this.restrictedFormat);
			}
			else if (inputYear === currentYear) {

				date.setFullYear(this.defaultServerYear);

				var convertedDate = Ext.Date.format(date, this.format);
				this.setValue(convertedDate);

				valueToRaw = this.getRawValue();
			}
			else {
				valueToRaw = this.callParent([value]);
			}

		}
		return valueToRaw;
	}

});
