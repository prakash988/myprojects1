/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 24.05.2018
 */
Ext.define('PSAFS.overrides.Radio', {
	override: 'Ext.form.field.Checkbox',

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

		return PSAFS.utils.MandantUtils.getMandantUI('radio-button-', mandantContext);
	}
});