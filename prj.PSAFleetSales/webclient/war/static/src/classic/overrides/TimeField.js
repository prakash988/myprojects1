/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 28.05.2018
 */
Ext.define('PSAFS.overrides.TimeField', {
	override: 'BC.component.form.TimeField',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {
		highlight: true
	},

	initComponent: function () {
		this.callParent(arguments);
		this.getHighlight();
		if (this.getHighlight()) {
			this.addCls(this.getMandantUI());
		}
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('time-field-', mandantContext);
	}

});