/**
 * Car Model History Dialog
 *
 * @author Vivek.gn
 * @since 31-05-2021
 */
Ext.define('PSAFS.view.admin.model.CarModelHistoryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsCarModelHistoryDialog',

	requires: [
		'BC.EnumMetadata',
		'BC.component.Button',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.Fit',
		'Ext.toolbar.Fill',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CarModelHistoryBrowseViewOTOModel',
		'PSAFS.modelGen.admin.CarModelHistoryItemOTOModel'
	],

	minWidth: 1200,
	maxWidth: 2000,
	maxHeight: 700,
	modal: true,
	title: PSAFS.i18n.text.admin.model.CarModelHistoryDialog.CAR_MODEL_HISTORY,
	validateOnShow: true,

	resizable: true,

	layout: 'fit',

	listeners: {
		resize: function (component, x, y) {
			const grid = component.down('bcBrowseGridPanel');
			grid.setSize(x - 5, '100%');
		},
		beforeShow: function (component) {
			const parent = component.up(),
				parentWidth = parent.getWidth() - 40;
			let width;
			if (component.getMaxWidth() < parentWidth) {
				width = component.getMaxWidth();
			} else if (component.getMinWidth() < parentWidth) {
				width = parentWidth;
			} else {
				width = component.getMinWidth();
			}
			component.setWidth(width);
		}
	},

	bbar: [
		'->',
		BC.component.Button.createButtonClose({
			handler: 'onCarModelHistoryDialogClose'
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: PSAFS.EnumMetadata.grid.CarModelHistoryGridViewType.constants.DEFAULT.name,
			bind: {
				store: '{carModelHistoryGridStore}',
				selection: '{carModelHistoryGridSelectedRecord}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.admin.CarModelHistoryBrowseViewOTOModel.metadata.carModelHistoryListExportPermissionLevel.name
			},
			scrollable: true,

			columns: function () {
				const metaData = PSAFS.modelGen.admin.CarModelHistoryItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_NAME,
						metadata: metaData.carModelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.textarea.label.DESCRIPTION,
						tooltip: PSAFS.i18n.text.admin.model.field.textarea.label.DESCRIPTION,
						metadata: metaData.carModelDescription,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_CODE,
						metadata: metaData.carLineCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_NAME,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_LINE_NAME,
						metadata: metaData.carLineName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_CONDITION,
						metadata: metaData.commercialCarModelCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.COMMERCIAL_CAR_MODEL_VERSION_CONDITION,
						metadata: metaData.commercialCarModelVersionCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.tooltip.LOGISTIC_CAR_MODEL_VERSION_CONDITION,
						metadata: metaData.logisticCarModelVersionCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_SERIE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SERIE_CONDITION,
						metadata: metaData.carSerieCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_SPECIAL_SERIE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.tooltip.CAR_SPECIAL_SERIE_CONDITION,
						metadata: metaData.carSpecialSerieCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_DESIGN_CONDITION,
						metadata: metaData.carDesignCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_BODY_CONDITION,
						metadata: metaData.carBodyCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_ENGINE_CONDITION,
						metadata: metaData.carEngineCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_GEAR_BOX_CONDITION,
						metadata: metaData.carGearBoxCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.COUNTRY_CONDITION,
						metadata: metaData.countryCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CUSTOMER_SEGMENT_CONDITION,
						metadata: metaData.customerSegmentCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_MODEL_YEAR_CONDITION,
						metadata: metaData.carModelYearCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_CONDITION,
						tooltip: PSAFS.i18n.text.admin.model.field.label.CAR_FUEL_CONDITION,
						metadata: metaData.carFuelTypeCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.KATEGORIE,
						tooltip: PSAFS.i18n.text.KATEGORIE,
						metadata: metaData.carUtilizationTypeCondition,
						renderer: 'defaultConditionRenderer',
						filter: {
							operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.CHANGED_BY,
						tooltip: PSAFS.i18n.text.CHANGED_BY,
						metadata: metaData.changedByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.CHANGED_AT,
						tooltip: PSAFS.i18n.text.CHANGED_AT,
						metadata: metaData.changedAt,
						cellTooltip: true
					})
				]
			}
		}
	]
});