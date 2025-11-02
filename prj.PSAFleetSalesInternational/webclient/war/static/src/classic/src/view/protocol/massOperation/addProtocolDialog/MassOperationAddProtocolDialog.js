/**
 * MassOperation AddProtocol Dialog
 *
 * @author ilja.meleskevic
 * @since 23/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsMassOperationAddProtocolDialog',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.TransactionSelectionGridPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.Check',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialogController',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialogViewModel'
	],

	viewModel: { type: 'psafsMassOperationAddProtocolDialogViewModel' },
	controller: /*  */ 'psafsMassOperationAddProtocolDialogController',

	scrollable: true,
	modal: true,
	autoWidth: true,
	autoHeight: true,
	autoMaxHeight: false,
	maxHeight: 780,

	title: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.TITLE,

	form: {
		bodyPadding: 0,
		trackResetOnLoad: true,
		validateOnShow: true,
		bindToRecord: 'availableProtocolMassModificationData',
		bbar: [
			'->',
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.button.ADDSELECTED,
				handler: 'onAddSelectedProtocols',
			}),

			PSAFS.component.Button.createButtonClose({
				handler: 'onClose',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'bcBrowseGridPanel',
				height: 400,
				gridConfig: 'later',
				bind: {
					store: '{gridStore}',
					gridConfig: '{gridConfig}',
					selection: '{selectedRecord}'
				},
				listeners: {
					beforecellclick: 'onBeforeGridCellClick'
				},
				viewConfig: {
					/**
					 * Highlights nonselectable rows and hide checkbox
					 * @param record
					 * @returns {string}
					 */
					getRowClass: function (record) {
						return (record.get(PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel.metadata.selectable.name))
							? 'psafs-protocol-massoperation-addProtocol-dialog-cursorPointer'
							: 'psafs-protocol-massoperation-addProtocol-dialog-nonSelectable';
					},

				},

				plugins: [
					{
						ptype: 'bcTransactionSelectionGridPlugin',
						id: 'massOperationAddProtocolGridPlugin',
						//set own permission to enable bcTransactionSelectionGridPlugin functionality
						permissionFieldName: 'availableProtocolMassModificationProtocolBulkPermissionLevel',
						checkColumnDataIndex: PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel.metadata.isSelected.name,
						extraParamsName: 'transactionSelectionExtraParams',
						transactionIdName: 'transactionId',
						// BL sends transactionId each time dialog is opened, not necessary to set it here
						urlStartTransaction: 'null',
						// emptyFn to fulfill this property
						urlCloseTransaction: 'massOperation/closeProtocolModificationDescriptorTransaction.json',
						urlSelect: 'massOperation/selectAvailableProtocolMassModificationProtocol.json',
						urlDeselect: 'massOperation/deselectAvailableProtocolMassModificationProtocol.json',
						urlSelectAll: 'massOperation/readSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess.json',
						urlDeselectAll: 'massOperation/readDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess.json',
						urlInvertSelection: 'massOperation/readInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess.json',
						idPropertyName: 'protocolId',
						targetForRefresh: 'store',

						/**
						 * @override to render buttons at the end of toolbar
						 */
						insertItemsLast: function (grid, menuItems) {
							const tt = grid.getDockedItems('toolbar[dock="top"]');
							if (tt.length > 0) {
								let i = tt[0].items.findIndexBy(function (item) {
									return item.isFill;
								});
								this.toolbarButtons = this.toolbarButtons = tt[0].insert(i, menuItems);
							} else {
								const toolbar = grid.addDocked({
									xtype: 'toolbar',
									dock: 'top'
								});
								this.toolbarButtons = toolbar.add(menuItems);
							}
						},
					},
				],
				style: {
					border: '1px solid LightGray'
				},
				flex: 1,
				scrollable: true,
				columns: function () {
					const m = PSAFS.modelGen.protocol.massoperation.AvailableProtocolMassModificationProtocolItemOTOModel.metadata,
						getCol = BC.utils.ClassicGridUtils.getColumnByType;

					return [
						getCol({
							xtype: 'checkcolumn',
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.isSelected.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.isSelected.TOOLTIP,
							metadata: m.isSelected,
							cellTooltip: true,
							listeners: {
								beforecheckchange: 'onBeforecheckchange'
							},
						}),
						PSAFS.component.grid.ColumnFactory.brandFilterColumn(m.mandant, 'massOperation/readAvailableFilterMandantList.json'),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.customerNationalIdent.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.customerNationalIdent.TOOLTIP,
							metadata: m.customerNationalIdent,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.customerLegalName.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.customerLegalName.TOOLTIP,
							metadata: m.customerLegalName,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolCode.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolCode.TOOLTIP,
							metadata: m.protocolCode,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.promoCodes.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.promoCodes.TOOLTIP,
							metadata: m.promoCodes,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.validSince.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.validSince.TOOLTIP,
							metadata: m.validSince,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.validUntil.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.validUntil.TOOLTIP,
							metadata: m.validUntil,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolState.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolState.TOOLTIP,
							metadata: m.protocolState,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.ownerUserName.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.ownerUserName.TOOLTIP,
							metadata: m.ownerUserName,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolTypeName.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolTypeName.TOOLTIP,
							metadata: m.protocolTypeName,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolSalesType.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolSalesType.TOOLTIP,
							metadata: m.protocolSalesType,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolLevel.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.protocolLevel.TOOLTIP,
							metadata: m.protocolLevel,
							cellTooltip: true,
						}),
						PSAFS.component.grid.ColumnFactory.confidentialColumn(m.confidential),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.changedAt.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.changedAt.TOOLTIP,
							metadata: m.changedAt,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.changedByUserName.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.column.changedByUserName.TOOLTIP,
							metadata: m.changedByUserName,
							cellTooltip: true,
						}),
						getCol({
							text: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.invalidReasons.TEXT,
							tooltip: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog.invalidReasons.TOOLTIP,
							metadata: m.invalidReasons,
							cellTooltip: true,
							sortable: false,
							filter: null
						}),
					]
				}
			}
		]
	}
});