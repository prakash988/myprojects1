/**
 * Datefield override to support mandant styling
 *
 * @author adam.dressler
 * @since 25.05.2018
 */

Ext.define('PSAFS.overrides.FileUploadField', {
	override: 'BC.component.form.FileUploadField',

	uses: [
		'BC.utils.ResourceUtils'
	],

	/* HPTASK simon.kohout 17.09.2020 17:37 ? */
	//reset: Ext.emptyFn,

	constructor: function (fileUploadField) {
		fileUploadField.fileField = fileUploadField.fileField || {};
		fileUploadField.fileField.buttonConfig = { highlight: true };
		this.callParent(arguments)
	},

	initComponent: function () {

		if (this.getFileField()) {
			this.getFileField().buttonConfig = { highlight: true }
		}
		this.callParent(arguments);
		this.addCls('file-upload-psa');

		var removeButton = this.getRemoveButton();
		removeButton.addCls('remove-button-psa');

		if (this.getDownloadAllowed()) {
			this.on({
				download: function (value) {
					BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia",
						{ "docId": value.id },
						true
					);
				}
			});
		}
	}
});