/**
 * bcFormPanel override with support of defaultPadding
 *
 * @author adam.dressler
 * @since 18.06.2018
 */
Ext.define('PSAFS.overrides.FormPanel', {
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
	},

	//TODO 2023-01-19 PDA remove the "updateFieldDescriptorList" method after the dependency update on lib.Sencha.bc.common 7.2.7+
	updateFieldDescriptorList: function (fieldDescriptorList) {
		if (fieldDescriptorList && this.items && this.items.length > 0) {
			var fields,
				/** @type {BC.FieldDescriptorOTO} **/
				fieldDescriptor;

			for (var i = 0; i < fieldDescriptorList.length; i++) {
				fieldDescriptor = fieldDescriptorList[i];
				fields = this.query('component[name=' + fieldDescriptor.fieldName + '][isFormField=true]');
				for (var j = 0; j < fields.length; j++) {
					this.resolveFieldDescriptor(fields[j], fieldDescriptor);
				}
			}
		}
	},
});