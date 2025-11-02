/**
 * bcFormPanel override with support of defaultPadding
 *
 * @author vladislav.kostka
 * @since 25.01.2019
 */
Ext.define('HDSM.overrides.FormPanel', {
	override: 'BC.component.form.FormPanel',

	config: {

		/**
		 * @cfg {Boolean} useDefaultPadding - if true, default padding (14px) will be used
		 */
		useDefaultPadding: false
	},

	initComponent: function (formPanel) {
		this.callParent(arguments);
		if (this.getUseDefaultPadding()){
			this.addCls('form-default-padding');
		}
		if (this.getMarkEditableFields()) {
			this.removeBodyCls(this.markEditableFieldsClass);
			this.addBodyCls(this.getEditableFieldCls());
			this.addCls(this.getEditableFieldCls());
		}
	},

	getEditableFieldCls: function () {
		return this.markEditableFieldsClass;
	}
});