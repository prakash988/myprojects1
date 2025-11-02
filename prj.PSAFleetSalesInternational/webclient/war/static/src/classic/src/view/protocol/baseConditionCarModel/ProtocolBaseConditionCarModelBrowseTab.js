/**
 * Protocol Base Condition Car Model Browse Tab
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolBaseConditionCarModelBrowseTab',

	requires: [
		'BC.component.form.NumberField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.grid.column.Widget',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel',
		'PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTabController',
		'PSAFS.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTabViewModel'
	],

	uses: [
		'PSAFS.modelGen.common.IntegerCellValueOTOModel'
	],


	viewModel: { type: 'psafsProtocolBaseConditionCarModelBrowseTabViewModel' },
	controller: /*  */ 'psafsProtocolBaseConditionCarModelBrowseTabController',

	title: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.TITLE,

	layout: 'fit',

	listeners: {
		activate: 'onActivateRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{protocolBaseConditionCarModelDataModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			rowNumbererConfig: null,
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onAddCarModel',
						text: PSAFS.i18n.text.admin.model.btn.text.ADD_MODEL,
						hidden: true,
						bind: {
							permissionLevel: '{' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel.metadata.protocolBaseConditionCarModelAddingPermissionLevel.name + '}'
						},
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
					}),
				],
				prependButtons: true,
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelBrowseViewOTOModel.metadata.protocolBaseConditionCarModelListExportPermissionLevel.name
			},
			flex: 1,
			plugins: [{
				ptype: 'bcCellEditingPlugin',
				clicksToEdit: 1,
				listeners: {
					beforeedit: 'onBeforeCellEdit',
					edit: 'onCellEdit'
				},
				getObjectRecordValue: function (recordValue, editorValue) {
					recordValue[PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name] = editorValue;
					return recordValue;
				},
				beforeEdit: function (field) {
					field.value = field.originalValue.value;
				},

			}],
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.SORTORDER,
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.sortOrder.TOOLTIP,
						metadata: metaData.sortOrder,
						cellTooltip: true,

					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.CARMODELCODE,
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.CARMODELCODE,
						metadata: metaData.carModelCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.CARMODELNAME,
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.CARMODELNAME,
						metadata: metaData.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.DEFAULTDISCOUNT,
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.DEFAULTDISCOUNT,
						metadata: metaData.defaultDiscount,
						renderer: 'defaultDiscountRenderer',
						editor: {
							xtype: 'bcNumberField',
							height: 22,
							fieldStyle: 'text-align:right;'
						},
						cellTooltip: true
					}),
					{
						text: PSAFS.i18n.text.protocol.grid.column.REQUESTEDDEALERRESTMARGIN,
						height: 80,
						style: { 'text-align': 'center' },
						columns: [
							getCol({
								text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.PERCENT,
								tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.DEFAULTDEALERRESTMARGIN,
								metadata: metaData.defaultDealerRestMargin,
								format: BC.utils.NumberUtils.formats.DECIMAL_PERCENT,
								style: { 'text-align': 'center' },
								align: 'center',
								renderer: 'defaultDealerRestMarginRenderer',
								editor: {
									xtype: 'bcNumberField',
									height: 22,
									fieldStyle: 'text-align:right;'
								},
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.AMOUNT,
								tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.DEFAULTDEALERRESTMARGINAMOUNT,
								metadata: metaData.defaultDealerRestMarginAmount,
								style: { 'text-align': 'center' },
								align: 'center',
								renderer: 'defaultDealerRestMarginAmountRenderer',
								editor: {
									xtype: 'bcNumberField',
									height: 22,
									fieldStyle: 'text-align:right;'
								},
								cellTooltip: true
							}),
						]
					},
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.DEFAULTLCDVCODE,
						bind: {
							text: '{defaultCarModelVersionCodeText}'
						},
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.DEFAULTLCDVCODE,
						metadata: metaData.defaultCarModelVersionCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.label.DEFAULTCARMODELVERSIONNAME,
						tooltip: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.column.tooltip.DEFAULTCARMODELVERSIONNAME,
						metadata: metaData.defaultCarModelVersionName,
						cellTooltip: true
					}),
					{
						xtype: 'widgetcolumn',
						formLine: true,
						flex: 1,
						minWidth: 220,
						widget: {
							xtype: 'container',
							bind: {
								hidden: '{!record}'  //This binding must be here otherwise button's binding will not work
							},
							items: [
								PSAFS.component.Button.createButton({
									text: PSAFS.i18n.text.view.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.button.text.LCDVVERSIONS,
									tooltip: PSAFS.i18n.text.protocol.baseConditionCarModel.ProtocolBaseConditionCarModelBrowseTab.button.text.VERIONSBTNTOOLTIP,
									actionButtonName: 'lcdvVersionsButton',
									formLine: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onLcdvVersionsButtonClick'
									},
									bind: {
										text: '{lcdvVersionsButtonText}',
										permissionLevel: '{record.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata.protocolBaseConditionCarModelVersionListViewingPermissionLevel.name + '}'
									}
								}),
								PSAFS.component.Button.createButtonDelete({
									actionButtonName: 'removeCarModelButton',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
									hidden: true,
									margin: '0 5 0 0',
									listeners: {
										buffer: 1, // A small buffer is added so that record get added to the event
										click: 'onRemoveCarModelClick'
									},
									bind: {
										permissionLevel: '{record.' + PSAFS.modelGen.protocol.condition.ProtocolBaseConditionCarModelItemOTOModel.metadata.protocolBaseConditionCarModelRemovingPermissionLevel.name + '}'
									}
								})

							]
						}
					},
				]
			}  //columns end
		}  // browseGrid end
	]
});