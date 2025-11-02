/**
 * Protocol Base Condition Option Sub Tab
 *
 * @author bretislav.kindl
 * @since 13.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolBaseConditionOptionSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.BooleanCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionItemOTOModel',
		'PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTabController',
		'PSAFS.view.protocol.condition.option.ProtocolBaseConditionOptionSubTabModel'
	],


	viewModel: { type: 'psafsProtocolBaseConditionOptionSubTabModel' },
	controller: /*  */ 'psafsProtocolBaseConditionOptionSubTabController',

	layout: {
		type: 'fit'
	},

	title: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedBaseConditionOptionRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionBrowseViewOTOModel.metadata.protocolBaseConditionOptionListExportPermissionLevel.name
			},
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedBaseConditionOptionRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.CARMODELOPTIONCATEGORYNAME,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.carModelOptionCategoryName.TOOLTIP,
						metadata: metaData.carModelOptionCategoryName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.CARMODELOPTIONCODE,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.carModelOptionCode.TOOLTIP,
						metadata: metaData.carModelOptionCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.CARMODELOPTIONNAME,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.carModelOptionName.TOOLTIP,
						metadata: metaData.carModelOptionName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.CARMODELOPTIONTYPE,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.carModelOptionType.TOOLTIP,
						metadata: metaData.carModelOptionType,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.DISCOUNT,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.discount.TOOLTIP,
						metadata: metaData.discount,
						align: 'center',
						renderer: 'discountRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.SELECTED,
						tooltip: PSAFS.i18n.text.view.protocol.condition.option.ProtocolBaseConditionOptionSubTab.grid.column.selected.TOOLTIP,
						metadata: metaData.selected,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						cellTooltip: true
					})
				]
			}  //columns end
		}  // browseGrid end
	]
});