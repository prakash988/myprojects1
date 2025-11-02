/**
 *
 * @author adam.dressler
 * @since 09.10.2018
 */
Ext.define('PSAFS.overrides.FieldSet', {
	override: 'Ext.form.FieldSet',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	initComponent: function () {
		this.callParent(arguments);
		this.addCls(this.getMandantUI());
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('fieldset-', mandantContext);
	}
});