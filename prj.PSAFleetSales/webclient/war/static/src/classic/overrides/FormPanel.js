/**
 * bcFormPanel override with support of defaultPadding
 *
 * @author adam.dressler
 * @since 18.06.2018
 */
Ext.define('PSAFS.overrides.FormPanel', {
	override: 'BC.component.form.FormPanel',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {

		/**
		 * @cfg {Boolean} useDefaultPadding - if true, default padding (14px) will be used
		 */
		useDefaultPadding: false
	},

	initComponent: function (formPanel) {
		this.callParent(arguments);
		var mandantContext = (this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext) || BC.userContext;

		if (this.getUseDefaultPadding()){
			this.addCls('form-default-padding');
		}

		if (this.getMarkEditableFields()) {
			this.removeBodyCls(this.markEditableFieldsClass);
			this.addBodyCls(this.getEdiatbleFieldCls());
		}
	},

	getEdiatbleFieldCls: function () {
		// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI(this.markEditableFieldsClass+'-', mandantContext);
	}
});