/**
 * Car Model Browse Grid
 *
 * @author ilja.meleskevic
 * @since 7/12/2023
 */
Ext.define('SDBP.view.carModel.browse.CarModelBrowseGrid', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarModelBrowseGrid',

	requires: [
		'BC.EnumMetadata',
		'BC.IconClassMap',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.CarModelBrowseViewOTOModel',
		'SDBP.modelGen.admin.car.CarModelItemOTOModel',
		'SDBP.view.carModel.browse.CarModelBrowseGridController',
		'SDBP.view.carModel.browse.CarModelBrowseGridViewModel'
	],

	viewModel: {
		type: 'sdbpCarModelBrowseGridViewModel'
	},

	controller: 'sdbpCarModelBrowseGridController',

	listeners: {
		activate: 'onActivateRefresh',

	},

	title: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.TITLE,

	items: [

		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.CarModelGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.car.CarModelBrowseViewOTOModel.metadata.carModelListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',

			},

			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onBtnNew',
						hidden: true,
						bind: {
							permissionLevel: '{carModelCreationPermissionLevel}'
						}
					}),

					BC.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: false,
						bind: {
							disabled: '{!selectedRecord}'
						}
					})
				],
				prependButtons: true
			},

			columns: function () {
				const m = SDBP.modelGen.admin.car.CarModelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.active.TOOLTIP,
						metadata: m.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CARBRAND,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.carBrand.TOOLTIP,
						metadata: m.carBrand,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{availableCarBrandListStore}'
							},
						},
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CARMODELCODE,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.carModelCode.TOOLTIP,
						metadata: m.carModelCode,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CARMODELNAME,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.carModelName.TOOLTIP,
						metadata: m.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.USED,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.used.TOOLTIP,
						metadata: m.used,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CREATEDAT,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.createdAt.TOOLTIP,
						metadata: m.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CREATEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.createdByUserName.TOOLTIP,
						metadata: m.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.changedAt.TOOLTIP,
						metadata: m.changedAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.CHANGEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.carModel.browse.CarModelBrowseGrid.column.changedByUserName.TOOLTIP,
						metadata: m.changedByUserName,
						cellTooltip: true
					}),
				];
			},
		}
	]
});