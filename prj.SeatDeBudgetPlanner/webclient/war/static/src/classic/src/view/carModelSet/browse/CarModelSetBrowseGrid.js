/**
 * Car Model Set Browse Grid
 *
 * @author ilja.meleskevic
 * @since 7/25/2023
 */
Ext.define('SDBP.view.carModelSet.browse.CarModelSetBrowseGrid', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarModelSetBrowseGrid',

	requires: [
		'BC.IconClassMap',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.admin.car.CarModelSetBrowseViewOTOModel',
		'SDBP.modelGen.admin.car.CarModelSetItemOTOModel',
		'SDBP.view.carModelSet.browse.CarModelSetBrowseGridController',
		'SDBP.view.carModelSet.browse.CarModelSetBrowseGridViewModel'
	],

	viewModel: {
		type: 'sdbpCarModelSetBrowseGridViewModel'
	},

	controller: 'sdbpCarModelSetBrowseGridController',

	listeners: {
		activate: 'onActivateRefresh',

	},

	title: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.TITLE,

	items: [

		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.CarModelSetGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
			},
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.car.CarModelSetBrowseViewOTOModel.metadata.carModelSetListExportPermissionLevel.name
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
							permissionLevel: '{carModelSetCreationPermissionLevel}'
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
				const m = SDBP.modelGen.admin.car.CarModelSetItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.ACTIVE,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.active.TOOLTIP,
						metadata: m.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.YEAR,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.year.TOOLTIP,
						metadata: m.year,
						format: BC.utils.NumberUtils.formats.NONE,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.PLANNINGINSTRUMENTTYPE,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.planningInstrumentType.TOOLTIP,
						metadata: m.planningInstrumentType,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.USED,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.used.TOOLTIP,
						metadata: m.used,
						iconMapper: BC.IconClassMap,
						iconOnly: true,
						cellTooltip: true
					}),

					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.CREATEDAT,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.createdAt.TOOLTIP,
						metadata: m.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.CREATEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.createdByUserName.TOOLTIP,
						metadata: m.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.CHANGEDAT,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.changedAt.TOOLTIP,
						metadata: m.changedAt,
						cellTooltip: true
					}),
					getCol({
						text: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.CHANGEDBYUSERNAME,
						tooltip: SDBP.i18n.text.view.carModelSet.browse.CarModelSetBrowseGrid.column.changedByUserName.TOOLTIP,
						metadata: m.changedByUserName,
						cellTooltip: true
					}),
				];
			},
		}
	]
});