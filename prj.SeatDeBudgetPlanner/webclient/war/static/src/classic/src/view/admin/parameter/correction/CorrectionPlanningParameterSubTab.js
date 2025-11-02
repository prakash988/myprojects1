/**
 * correction PlanningParameter SubTab
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpCorrectionPlanningParameterSubTab',

	requires: [
		'BC.IconClassMap',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'SDBP.EnumMetadata',
		'SDBP.component.admin.parameter.AffectedCarsGridColumn',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterBrowseViewOTOModel',
		'SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTabController',
		'SDBP.view.admin.parameter.correction.CorrectionPlanningParameterSubTabViewModel',
		'SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog'
	],

	uses: [
		'BC.component.Button',
		'SDBP.modelGen.admin.planning.CorrectionPlanningParameterItemOTOModel'
	],

	viewModel: { type: 'sdbpCorrectionPlanningParameterSubTabViewModel' },
	controller: /* */ 'sdbpCorrectionPlanningParameterSubTabController',

	title: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.TITLE,

	listeners: {
		activate: 'onActivateRefresh',
	},

	/**
	 * @private
	 */
	correctionPlanningParameterDetailDialogConfig: {
		xtype: 'sdbpCorrectionPlanningParameterDetailDialog',
		//lazyConfigName: 'correctionPlanningParameterDetailDialog',
		listeners: {
			datachanged: 'onRefresh'
		}
	},

	/**
	 * @private
	 */
	correctionPlanningParameterDetailDialog: null,

	/**
	 * @returns {SDBP.view.admin.parameter.correction.detail.CorrectionPlanningParameterDetailDialog}
	 */
	getCorrectionPlanningParameterDetailDialog: function () {
		if (!this.correctionPlanningParameterDetailDialog || this.correctionPlanningParameterDetailDialog.isDestroyed) {
			this.correctionPlanningParameterDetailDialog = this.add(this.correctionPlanningParameterDetailDialogConfig);
		}
		return this.correctionPlanningParameterDetailDialog;
	},

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},

			listeners: {
				itemdblclick: 'onBtnDetail',
			},

			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onBtnNew',
						hidden: true,
						bind: {
							permissionLevel: '{correctionPlanningParameterCreationPermissionLevel}'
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
			exportConfig: {
				permissionFieldName: SDBP.modelGen.admin.planning.CorrectionPlanningParameterBrowseViewOTOModel.metadata.correctionPlanningParameterListExportPermissionLevel.name
			},

			columns: function () {
				const meta = SDBP.modelGen.admin.planning.CorrectionPlanningParameterItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_CORRECTIONPLANNINGPARAMETERCODE_NAME_ID,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_CORRECTIONPLANNINGPARAMETERCODE_TOOLTIP_ID,
						metadata: meta.correctionPlanningParameterCode
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_PARAMETERDISCRIMINATOR_NAME_ART,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_PARAMETERDISCRIMINATOR_TOOLTIP_ART_DES_VERZOGERERS_BESCHLEUNIGERS,
						metadata: meta.parameterDiscriminator
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_DISCRIMINATORCODES_NAME_CODE,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_DISCRIMINATORCODES_TOOLTIP_STANDZEIT_HLB,
						metadata: meta.discriminatorCodes
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_PARAMETERTYPE_NAME_PERIODE,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_PARAMETERTYPE_TOOLTIP_PERIODE,
						metadata: meta.parameterType,
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_CORRECTIONINDAYS_NAME_EINFLUSS_TAGE,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_CORRECTIONINDAYS_TOOLTIP_EINFLUSS_IN_TAGEN,
						metadata: meta.correctionInDays
					}),

					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.TOOLTIP,
						metadata: meta.validSince,
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.validSince.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.validSince.TOOLTIP,
						metadata: meta.validUntil
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.createdAt.NAME,
						tooltip: SDBP.i18n.text.correctionPlanningParameterBrowseGrid.column.createdAt.TOOLTIP,
						metadata: meta.createdAt,
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_CORRECTION_CORRECTIONPLANNINGPARAMETERBROWSEGRID_COLUMN_CREATEDBYUSERNAME_NAME_ERSTELLT_VON,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.createdByUserName.TOOLTIP,
						metadata: meta.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.NAME1,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.TOOLTIP1,
						metadata: meta.changedAt
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.changedAt.NAME,
						tooltip: SDBP.i18n.text.correctionPlanningParameterBrowseGrid.column.changedAt.TOOLTIP,
						metadata: meta.changedByUserName,
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.active.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.active.TOOLTIP,
						iconMapper: BC.IconClassMap,
						metadata: meta.active,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.inEffect.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.correction.correctionPlanningParameterBrowseGrid.column.inEffect.TOOLTIP,
						metadata: meta.inEffect,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					{
						xtype: 'sdbpAffectedCarGridColumn',
						planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.CORRECTION
					}
				]
			}
		}
	]
});
