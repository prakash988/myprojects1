/**
 * Protocol Overlapping Fix Configuration Dialog
 *
 * @author petr.darbujan
 * @since 16.07.2021
 */
Ext.define('PSAFS.view.admin.protocol.ProtocolOverlappingFixConfigurationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolOverlappingFixConfigurationDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.data.Store',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'Ext.data.proxy.Memory'
	],

	title: PSAFS.i18n.text.admin.protocol.ProtocolOverlappingFixConfigurationDialog.TITLE,
	modal: true,
	width: 500,

	listeners: {
		render: function () {
			const me = this;

			this.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'protocol/readProtocolOverlappingFixConfiguration.json'
				})
				.then(function (result) {
					/** @type {PSAFS.protocol.ProtocolOverlappingFixConfigurationOTO} */
					const data = result.data;

					if (result.success === true && data) {
						Ext.suspendLayouts();
						const mandantCombobox = me.down('combobox[name=mandant]')
						mandantCombobox.getStore().loadRawData(data.availableMandantList);
						mandantCombobox.setValue(data.mandant);
						me.marketId = data.marketId;
						Ext.resumeLayouts(true);
					}
				})
				.always(function () {
					me.setLoading(false);
				})
				.done();

		}
	},

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonGenerate({
				text: PSAFS.i18n.text.admin.protocol.ProtocolOverlappingFixConfigurationDialog.button.PREVIEW,
				handler: function () {
					const dialog = this.up('bcFormDialogWindow'),
						params = {
							mandantId: BC.utils.RecordUtils.idOf(dialog.down('combobox[name=mandant]').getValue()),
							marketId: dialog.marketId,
							customerId: BC.utils.RecordUtils.idOf(dialog.down('combobox[name=customer]').getValue())
						};


					BC.utils.ResourceUtils.generateAndDownloadFile({
						requestConfig: {
							url: 'protocol/readFixOverlappingProtocolsPreviewAsyncProcess.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						}
					}, true);
				},
				formBind: true
			}),
			'->',
			PSAFS.component.Button.createButtonGenerate({
				text: BC.i18n.text.common.btn.ok.LABEL,
				handler: function () {
					const dialog = this.up('bcFormDialogWindow'),
						params = {
							mandantId: BC.utils.RecordUtils.idOf(dialog.down('combobox[name=mandant]').getValue()),
							marketId: dialog.marketId,
							customerId: BC.utils.RecordUtils.idOf(dialog.down('combobox[name=customer]').getValue())
						};

					Ext.MessageBox.confirm(BC.i18n.text.common.dlg.warning.TITLE, PSAFS.i18n.text.admin.protocol.ProtocolOverlappingFixConfigurationDialog.CONFIRMATION_MSG, function (btn) {
						if (btn === 'yes') {
							BC.utils.ResourceUtils.generateAndDownloadFile({
								requestConfig: {
									url: 'protocol/readFixOverlappingProtocolsAsyncProcess.json',
									params: BC.utils.RequestUtils.encodeRequestParams(params)
								},
								finishCallbackFn: function (result, success) {
									if (success) {
										dialog.destroy();
									}
								}
							}, true);

						}
					});
				},
				formBind: true
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function () {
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
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.protocol.ProtocolOverlappingFixConfigurationDialog.field.MANDANT,
				name: 'mandant',
				queryMode: 'local',
				allowBlank: false,
				editable: true,
				forceSelection: true,
				store: {
					type: 'bcKeyValueStore',
					proxy: {
						type: 'memory'
					}
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.protocol.ProtocolOverlappingFixConfigurationDialog.field.CUSTOMER,
				name: 'customer',
				editable: true,
				forceSelection: true,
				minChars: 3,
				queryMode: 'remote',
				queryCaching: false,
				store: {
					type: 'bcStore',
					url: 'customer/readCustomers.json',
					// proxy: {
					// 	extraParams: {
					// 		bonusId: '{bonusId}',
					// 		excludedCustomerIdList: '{excludedCustomerIdList}',
					// 	}
					// }
				},

			}
		]
	}
});