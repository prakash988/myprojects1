/**
 * Subsidiary Import Log Dialog
 *
 * @author bretislav.kindl
 * @since 09.02.2022
 */

Ext.define('PSAFS.view.customer.subsidiary.SubsidiaryImportLogDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsSubsidiaryImportLogDialog',


	requires: [
		'BC.utils.ResourceUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.customer.subsidiary.SubsidiaryImportLogDialog.TITLE,
	modal: true,
	width: 500,

	viewModel: {
		formulas: {
			messageText: {
				bind: '{dialogData}',
				/**
				 * @type {PSAFS.customer.subsidiary.CustomerSubsidiaryImportResultOTO} dialogData
				 */
				get: function (dialogData) {
					let outputText = '';
					if (dialogData.success) {
						outputText = PSAFS.i18n.text.customer.subsidiary.SubsidiaryImportLogDialog.textMessage.SUCCESS_TRUE;
					} else {
						outputText = PSAFS.i18n.text.customer.subsidiary.SubsidiaryImportLogDialog.textMessage.SUCCESS_FALSE;
						outputText += "</br>";
						dialogData.errorList.forEach((error) => {
							outputText += "</br>";
							outputText += error;
							outputText += "</br>";
						});
					}
					return outputText;
				}
			}
		},

		data: {
			/**
			 * @type {PSAFS.customer.subsidiary.CustomerSubsidiaryImportResultOTO} dialogData
			 */
			dialogData: null
		}
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.customer.subsidiary.SubsidiaryImportLogDialog.LOG_DOWNLOAD_BUTTON,
				bind: {
					disabled: '{!dialogData.documentId}'
				},
				handler: function () {
					const dlg = this.up('bcFormDialogWindow');
					BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
						docId: dlg.lookupViewModel().get('dialogData.documentId')
					}, true, { mandantContext: dlg.lookupViewModel().get('mandantContext') })
				}
			}),
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: function () {
					this.up('psafsCustomerSubsidiaryBrowseSubTab').fireEvent('datachanged');//TODO try to implement with events
					this.up('bcFormDialogWindow').destroy();
				}
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'box',
				autoScroll: true,
				maxHeight: 500,
				bind: {
					html: '{messageText}'
				}
			}
		]
	}
});