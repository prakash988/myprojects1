/**
 * Radio group to dynamically create radio items based on response data
 *
 * @author vivek.gn
 * @since 8/9/2019
 */
Ext.define('SDBP.component.RadioGroup', {
	extend: 'BC.component.form.RadioGroup',
	alias: 'widget.sdbpRadioGroup',

	uses: [
		'BC.utils.CommonUtils'
	],

	config: {
		availableData: null,
		radioValue: null
	},

	updateAvailableData: function (availableData) {
		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
			this.removeAll();
			for (var i = 0; i < availableData.length; i++) {
				this.add({
					xtype: 'radio',
					cls: 'radioBackgroundStyle',
					inputValue: availableData[i].id,
					boxLabel: availableData[i].text,
					margin: '5 0 5 0'
				});
			}
			this.updateRadioValue(this.getRadioValue());
		}, this);

	},

	updateRadioValue: function (val) {
		this.setValue(val);
	}
});