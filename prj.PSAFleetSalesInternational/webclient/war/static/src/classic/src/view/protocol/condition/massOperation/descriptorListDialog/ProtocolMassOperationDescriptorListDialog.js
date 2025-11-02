/**
 * ProtocolMassOperationDescriptorListDialog
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolMassOperationDescriptorListDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel',
		'PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialogController',
		'PSAFS.view.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialogViewModel'
	],

	viewModel: { type: 'psafsProtocolMassOperationDescriptorListDialogViewModel' },
	controller: /*  */ 'psafsProtocolMassOperationDescriptorListDialogController',

	/**
	 * @event datachanged
	 */

	scrollable: true,
	modal: true,
	autoWidth: true,
	autoHeight: true,
	minWidth: 1000,
	maxWidth: 1730,
	minHeight: 500,
	maxHeight: 890,
	height: 700,
	closable: false,

	title: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.TITLE,


	listeners: {
		render: 'onRefresh'
	},

	config: {
		/** @cfg {String} protocolMassOperationId */
		protocolMassOperationId: null
	},

	updateProtocolMassOperationId: function(protocolMassOperationId){
		const vm =this.getViewModel();
		vm.set('protocolMassOperationId', protocolMassOperationId);
		vm.notify();
		vm.getStore('gridStore').reload();

	},

	form: {
		margin: 0,
		padding: 0,
		trackResetOnLoad: true,
		bindToRecord: 'dialogData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonClose({
				handler: 'onClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		fieldDefaults: {
			width: 350,
			margin: '0 0 5 0'
		},
		items: [
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.OPERATIONSTATECHANGEDAT,
				metadata: PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel.metadata.operationStateChangedAt
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.OPERATIONSTATECHANGEDBYUSERNAME,
				metadata: PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel.metadata.operationStateChangedByUserName
			},
			{
				xtype: 'bcDisplayField',
				fieldLabel: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.CREATEDBYUSERNAME,
				metadata: PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel.metadata.createdByUserName
			},
			{
				xtype: 'bcBrowseGridPanel',
				height: 500,
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selection}'
				},
				exportConfig: {
					permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorBrowseViewOTOModel.metadata.protocolOperationDescriptorListExportPermissionLevel.name
				},
				style: {
					border: '1px solid LightGray'
				},
				flex: 1,
				scrollable: true,
				columns: function () {
					const mItem = PSAFS.modelGen.protocol.massoperation.ProtocolOperationDescriptorItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.PROTOCOLCODE,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.protocolCode.TOOLTIP,
							metadata: mItem.protocolCode,
							renderer: 'protocolRenderer',
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.CUSTOMERNATIONALIDENT,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.customerNationalIdent.TOOLTIP,
							metadata: mItem.customerNationalIdent,
							renderer: 'customerRenderer',
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.CUSTOMERNAME,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.customerName.TOOLTIP,
							metadata: mItem.customerName,
							renderer: 'customerRenderer',
							cellTooltip: true
						}),
						getCol({
							text: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.OPERATIONTYPE,
							tooltip: PSAFS.i18n.text.protocol.condition.massOperation.descriptorListDialog.ProtocolMassOperationDescriptorListDialog.column.operationType.TOOLTIP,
							metadata: mItem.operationType,
							cellTooltip: true
						})
					]
				}
			}
		]
	}
});