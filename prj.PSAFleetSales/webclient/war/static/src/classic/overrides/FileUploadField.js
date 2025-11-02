/**
 * Datefield override to support mandant styling
 *
 * @author adam.dressler
 * @since 25.05.2018
 */

Ext.define('PSAFS.overrides.FileUploadField', {
	override: 'BC.component.form.FileUploadField',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	reset: Ext.emptyFn,

	constructor: function(fileUploadField){
		fileUploadField.fileField = fileUploadField.fileField || {};
		fileUploadField.fileField.buttonConfig = { highlight: true };
		this.callParent(arguments)
	},

	initComponent: function () {

		if (this.getFileField()){
			this.getFileField().buttonConfig = {highlight: true}
		}
		this.callParent(arguments);
		this.addCls(this.getMandantUI());

		var removeButton = this.getRemoveButton();
		removeButton.setHighlight(true);
		removeButton.addCls(this.getRemoveButtonCls());
	},

	getMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('file-upload-', mandantContext);
	},

	getRemoveButtonCls: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('remove-button-', mandantContext);
	}
});