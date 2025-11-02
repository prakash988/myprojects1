/**
 * ForCustomerCreationDialog
 *
 * @author ilja.meleskevic
 * @since 18/09/2024
 */
Ext.define('PSAFS.view.protocol.massCreation.ForCustomerCreationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsForCustomerCreationDialog',

	requires: [
		'BC.component.form.DateField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel',
		'PSAFS.view.protocol.massCreation.ForCustomerCreationDialogController',
		'PSAFS.view.protocol.massCreation.ForCustomerCreationDialogViewModel'
	],

	statics: {
		/**
		 * Opens the ForCustomerCreationDialog in either Create or Edit mode.
		 *
		 * @param {String} [customerId=null] - The ID of the customer - required for Create mode
		 * @param {String} [protocolMassOperationId=null] - The ID of the protocol mass operation - required for Edit mode
		 */
		openForCustomerCreationDialog: function (customerId = null, protocolMassOperationId = null) {
			return {
				xtype: 'psafsForCustomerCreationDialog',
				viewModel: {
					data: {
						customerId: customerId,
						protocolMassOperationId: protocolMassOperationId,
						dialogMode: customerId ? BC.utils.BehaviorUtils.modes.create : BC.utils.BehaviorUtils.modes.edit
					}
				}
			}
		}
	},

	viewModel: { type: 'psafsForCustomerCreationDialogViewMode' },
	controller: /*  */ 'psafsForCustomerCreationDialogController',

	title: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.title||Multi-brand Creation of Protocols##'),

	width: 800,
	modal: true,
	modeHolder: true,
	validateOnShow: true,
	bind: {
		mode: '{dialogMode}'
	},
	listeners: {
		render: 'onRefresh'
	},


	form: {
		bindToRecord: 'protocolMassCreationForCustomerCreationData',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [
			PSAFS.component.Button.createButtonOk({
				handler: 'onSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
				bind: {
					behavior: '{saveButtonBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onClose'
			})
		],

		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		fieldDefaults: {
			labelWidth: 100,
		},


		items: [
			{
				xtype: 'box',
				html: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.box.text||This dialog offers the possibility to create protocols for one client for several brands in one step. You will only be able to create protocols for brands that you have access to. The dialog will only offer these brands. Please enter Start- and End-date of the protocols and select a Protocol Type for each brand. If required, you can alse adapt the Promo Codes for each brand.</br> If you try to create a protocol for a brand that would lead th overlapping protocols, Fleet Sales will inform you that the protocol will not be created for that brand.##')
			},
			{
				xtype: 'fieldcontainer',
				margin: '20 0 0 0',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcDateField',
						fieldLabel: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.fieldLabel.protocolPeriodFrom||Protocol Period from##'),
						metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel.metadata.validSince,
						required: true,
						allowBlank: false,
						labelWidth: 200,
						bind: {
							maxValue: '{maximalValidSince}',
							minValue: '{minimalValidSince}'
						},
						listeners: {
							change: 'onDateChange'
						}
					},
					{
						xtype: 'bcDateField',
						fieldLabel: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.fieldLabel.protocolPeriodTill||till##'),
						metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel.metadata.validUntil,
						required: true,
						allowBlank: false,
						maxWidth: 300,
						margin: '0 0 0 50',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
						bind: {
							minValue: '{protocolMassCreationForCustomerCreationData.validSince}',
							behavior: '{validTillBehavior}'
						},
						listeners: {
							change: 'onDateChange'
						}
					},

				]
			},
			{
				xtype: 'container',
				reference: 'forCustomerCreationMandantListContainer',
				margin: '20 0 20 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'fieldcontainer',
						margin: '5 0 0 0',
						layout: {
							type: 'hbox',
							align: 'stretch'
						},

						items: [
							{
								xtype: 'box',
								html: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.htmlLabel.selectProtocolType||Select protocol type##'),
								style: 'font-weight: bold;',
								width: '55%'
							},
							{
								xtype: 'box',
								html: EXT.i18n.Localizator.createKey(PSAFS, '$$view.protocol.massCreation.ForCustomerCreationDialog.htmlLabel.selectPromoCode||Select promocode##'),
								style: 'font-weight: bold;',
								flex: 1
							}
						]
					}
				]
			}

		]
	}
});