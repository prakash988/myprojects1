/**
 * MassOperation CarModel Rules Dialog
 *
 * @author ilja.meleskevic
 * @since 30/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsMassOperationCarModelRulesDialog',

	requires: [
		'BC.component.Button',
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.CellValueOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel',
		'PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialogController',
		'PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialogViewModel'
	],

	viewModel: { type: 'psafsMassOperationCarModelRulesDialogViewModel' },
	controller: /*  */ 'psafsMassOperationCarModelRulesDialogController',

	/**
	 * Fires the datachanged event when the car model rules has been changed
	 * @event datachanged
	 */

	modeHolder: true,
	bind: {
		mode: '{dialogMode}',
	},

	modal: true,
	scrollable: true,
	autoHeight: true,
	resizable: true,
	width: 1140,
	minWidth: 980,

	title: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.TITLE,

	layout: 'fit',
	bbar: [
		'->',
		BC.component.Button.createButtonSave({
			iconCls: 'bc-button-next-icon',
			handler: 'onSave',
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{protocolMassModificationCarModelModificationPermissionLevel}'
			},
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancelEdit'
		}),
		PSAFS.component.Button.createButtonClose({
			handler: 'onClose'
		})
	],

	dockedItems: [
		{
			xtype: 'box',
			dock: 'top',
			html: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.INFOBOXTEXT,
			margin: 10
		}
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelBrowseViewOTOModel.metadata.protocolMassModificationCarModelListExportPermissionLevel.name
			},
			gridConfig: PSAFS.EnumMetadata.grid.ProtocolMassModificationCarModelGridViewType.constants.DEFAULT.name, //'later',
			bind: {
				store: '{gridStore}'
			},
			sortable: true,
			enableColumnMove: false,
			scrollable: true,
			plugins: [{
				ptype: 'bcCellEditingPlugin',
				id: 'carModelRulesCellEditingPlugin',
				clicksToEdit: 1,
				listeners: {
					edit: 'onCarModelRulesCellEdit',
					beforeedit: 'onCarModelRulesCellBeforeEdit'
				},
				/**
				 * @inheritDoc
				 */
				getObjectRecordValue: function (recordValue, editorValue) {
					if (recordValue.value.hasOwnProperty('text')) {
						recordValue[PSAFS.modelGen.common.CellValueOTOModel.metadata.value.name] = editorValue;
						return recordValue;
					} else {
						recordValue.value = editorValue;
						return recordValue;
					}
				}
			}],

			columns: function () {
				const m = PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;
				return [
					{
						text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.column.models.TEXT,
						style: { 'text-align': 'center' },
						menuDisabled: true,
						flex: 1,
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.modelId.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.modelId.TOOLTIP,
								metadata: m.carModelCode,
								cellTooltip: true,
								menuDisabled: true,

							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.modelName.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.modelName.TOOLTIP,
								metadata: m.carModelName,
								cellTooltip: true,
								menuDisabled: true,
								flex: 1
							})
						]
					},
					{
						text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.column.newDiscount.TEXT,
						style: { 'text-align': 'center' },
						menuDisabled: true,
						columns: [
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.basedOn.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.basedOn.TOOLTIP,
								metadata: m.discountBasisType,
								menuDisabled: true,
								filter: {
									xtype: 'bcLocalizedEnumCombo',
									matchFieldWidth: true,
									addEmptyValue: true,
									enumName: PSAFS.EnumMetadata.protocol.ProtocolMassModificationCarModelDiscountBasisType.systemName
								},
								editor: {
									xtype: 'bcKeyValueCombo',
									matchFieldWidth: true,
									forceSelection: true,
									allowBlank: false,
									queryMode: 'local',
								},
								renderer: 'carModelRulesRenderer',
								cellTooltip: true,

							}),
							getCol({
								text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.addReduce.TEXT,
								tooltip: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.addReduce.TOOLTIP,
								metadata: m.discount,
								menuDisabled: true,
								align: 'right',
								paddingRight: '20px',
								editor: {
									xtype: 'bcNumberField',
									fieldStyle: 'text-align:right;'
								},
								renderer: 'carModelRulesDiscountRenderer',
								cellTooltip: true,
							})
						]
					},
					getCol({
						text: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.updateRule.TEXT,
						tooltip: PSAFS.i18n.text.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog.subColumn.updateRule.TOOLTIP,
						metadata: m.carModelUpdateRule,
						menuDisabled: true,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							matchFieldWidth: true,
							addEmptyValue: true,
							enumName: PSAFS.EnumMetadata.protocol.ProtocolMassModificationCarModelUpdateRule.systemName,
						},
						editor: {
							xtype: 'bcKeyValueCombo',
							matchFieldWidth: true,
							forceSelection: true,
							allowBlank: false,
							queryMode: 'local',
						},
						renderer: 'carModelRulesRenderer',
						style: { 'text-align': 'center' },
					})
				]
			}
		}
	]


});