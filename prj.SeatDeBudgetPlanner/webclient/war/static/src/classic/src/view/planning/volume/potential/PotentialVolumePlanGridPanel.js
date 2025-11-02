/**
 * Potential Volume Plan Table
 *
 * @author solan
 * @since 14-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanGridPanel', {
	extend: 'BC.component.grid.GridPanel',
	alias: 'widget.sdbpPotentialVolumePlanGridPanel',

	requires: [
		'BC.component.form.NumberField',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.utils.NumberUtils',
		'Ext.grid.feature.Grouping',
		'Ext.grid.feature.Summary',
		'Ext.util.Format',
		'SDBP.i18n',
		'SDBP.view.planning.volume.potential.PotentialVolumePlanTableViewModel'
	],
	viewModel: { type: 'sdbpPotentialVolumeTableViewModel' },

	uses: [
		'BC.utils.ClassicGridUtils',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel'
	],


	plugins: [{
		ptype: 'bcCellEditingPlugin',
		clicksToEdit: 1,
		listeners: {
			beforeedit: 'onBeforeCarModelCellEdit',
			edit: 'onCarModelCellEdit'
		}
	}],
	features: [{
		ftype: 'grouping',
		groupHeaderTpl: '{name}',
		showSummaryRow: true,
		collapsible: false,

	}, {
		ftype: 'summary',
		dock: 'bottom',
	}],
	border: true,
	enableColumnMove: false,
	showSummaryRow: true,

	cls: 'potential-volume-plan-grid',

	columns: function () {
		const getCol = function (config) {
				config.sortable = false;
				config.menuDisabled = true;
				return BC.utils.ClassicGridUtils.getColumnByType(config);
			},
			PotentialVolumePlanCarModelItemOTO = SDBP.modelGen.planning.volume.potential.PotentialVolumePlanCarModelItemOTOModel.metadata,
			controller = this.lookupController(),
			valuePreRenderer = function (rendererName, value, metaData, record) {
				value = Ext.util.Format.number(value, BC.utils.NumberUtils.formats.INTEGER);
				if (rendererName && Ext.isFunction(controller[rendererName])) {
					value = controller[rendererName].call(controller, value, metaData, record);
				}
				return value;
			};

		return [
			{
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.CARMODEL,
				menuDisabled: true,
				columns: [
					getCol({
						metadata: PotentialVolumePlanCarModelItemOTO.carModelCode,
						width: 70,
						summaryRenderer: function () {
							return SDBP.i18n.text.potential.volume.plan.grid.TOTAL;
						}
					}),
					getCol({
						metadata: PotentialVolumePlanCarModelItemOTO.carModelName,
						flex: 1,
						summaryType: function (records) {
							const carModelsInSummary = Ext.Array.filter(Ext.Array.unique(Ext.Array.map(records, function (record) {
								if (record && record.get('carBrand')) {
									return record.get('carBrand').text;
								} else {
									return null;
								}
							})), item => item != null);
							return carModelsInSummary.join(' ' + SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.CARMODELTOTALBRANDSEPARATOR + ' ');
						},
						summaryRenderer: function (value) {
							return value;
						}
					}),
				]
			},
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.POTENTIALVOLUMEVALUE,
				metadata: PotentialVolumePlanCarModelItemOTO.potentialVolumeValue,
				width: 100,
				renderer: function (value, metaData, record) {
					return valuePreRenderer('potentialLinkRenderer', value, metaData, record);
				},
				summaryRenderer: function (value, data, record, metaData) {
					return valuePreRenderer('potentialSumLinkRenderer', value, metaData, record);
				},
				summaryType: 'sum'
			}),
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.ACTUALVOLUMEPORTION,
				tooltip: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.ACTUALVOLUMEPORTION,
				metadata: PotentialVolumePlanCarModelItemOTO.actualVolumePortion,
				width: 100,
				renderer: function (value, metaData, record) {
					return valuePreRenderer('davonIstLinkRenderer', value, metaData, record);
				},
				summaryRenderer: function (value, data, record, metaData) {
					return valuePreRenderer('davonIstSumLinkRenderer', value, metaData, record);
				},
				summaryType: 'sum',
				bind: {
					hidden: '{actualVolumePortionHidden}'
				}
			}),
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.PERCENTAGE,
				metadata: PotentialVolumePlanCarModelItemOTO.plannedVolumeRate,
				width: 105,
				renderer: 'editRateRenderer',
				editor: {
					xtype: "bcNumberField",
					decimals: 1,
					minValue: 0,
					maxValue: 100
				},
				bind: {
					hidden: '{plannedVolumeRateHidden}'
				}
			}),
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.PLANNEDVOLUMEVALUE,
				metadata: PotentialVolumePlanCarModelItemOTO.plannedVolumeValue,
				width: 105,
				renderer: function (value, metaData, record) {
					return valuePreRenderer('editValueRenderer', value, metaData, record);
				},
				summaryRenderer: function (value, data, record, metaData) {
					return valuePreRenderer(null, value, metaData, record);
				},
				summaryType: 'sum',
				editor: {
					xtype: "bcNumberField",
					decimals: 0,
					minValue: 0
				},
				bind: {
					hidden: '{plannedVolumeValueHidden}'
				}
			}),
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.ACTUALVOLUMEVALUE,
				metadata: PotentialVolumePlanCarModelItemOTO.actualVolumeValue,
				width: 100,
				summaryType: 'sum',
				bind: {
					hidden: '{actualVolumeValueHidden}'
				},
				renderer: function (value, metaData, record) {
					value = valuePreRenderer('actualVolumeLinkRenderer', value, metaData, record);
					metaData.tdCls = 'item-actual';
					return value;
				},
				summaryRenderer: function (value, data, record, metaData) {
					value = valuePreRenderer('actualVolumeSumLinkRenderer', value, metaData, record);
					metaData.tdCls = 'item-actual';
					return value;
				},
			}),
			getCol({
				text: SDBP.i18n.text.view.planning.volume.potential.PotentialVolumePlanGridPanel.column.ACTUALPLANNEDDELTA,
				metadata: PotentialVolumePlanCarModelItemOTO.actualPlannedDelta,
				width: 100,
				summaryType: 'sum',
				bind: {
					hidden: '{actualPlannedDeltaHidden}'
				},
				renderer: function (value, metaData, record) {
					value = valuePreRenderer(null, value, metaData, record);
					metaData.tdCls = 'item-actual';
					return value;
				},
				summaryRenderer: function (value, data, record, metaData) {
					value = valuePreRenderer(null, value, metaData, record);
					metaData.tdCls = 'item-actual';
					return value;
				},
			})
		]
	}
});
