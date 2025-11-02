/**
 * transport PlanningParameter SubTab
 *
 * @author rulda
 * @date 9/2/2021
 */
Ext.define('SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpTransportPlanningParameterSubTab',

	requires: [
		'BC.IconClassMap',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.ClassicGridUtils',
		'SDBP.EnumMetadata',
		'SDBP.component.admin.parameter.AffectedCarsGridColumn',
		'SDBP.i18n',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterBrowseViewOTOModel',
		'SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTabController',
		'SDBP.view.admin.parameter.transport.TransportPlanningParameterSubTabViewModel'
	],

	uses: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.utils.NumberUtils',
		'SDBP.modelGen.admin.planning.TransportPlanningParameterItemOTOModel',
		'SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog'
	],

	viewModel: { type: 'sdbpTransportPlanningParameterSubTabViewModel' },
	controller: /* */ 'sdbpTransportPlanningParameterSubTabController',

	title: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.TITLE,

	listeners: {
		activate: 'onActivateRefresh',
	},

	/**
	 * @private
	 */
	transportPlanningParameterDetailDialogConfig: {
		xtype: 'sdbpTransportPlanningParameterDetailDialog',
		listeners: {
			datachanged: 'onRefresh'
		}
	},

	/**
	 * @private
	 */
	transportPlanningParameterDetailDialog: null,

	/**
	 * @returns {SDBP.view.admin.parameter.transport.detail.TransportPlanningParameterDetailDialog}
	 */
	getTransportPlanningParameterDetailDialog: function () {
		if (!this.transportPlanningParameterDetailDialog || this.transportPlanningParameterDetailDialog.isDestroyed) {
			this.transportPlanningParameterDetailDialog = this.add(this.transportPlanningParameterDetailDialogConfig);
		}
		return this.transportPlanningParameterDetailDialog;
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
							permissionLevel: '{transportPlanningParameterCreationPermissionLevel}'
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
				permissionFieldName: SDBP.modelGen.admin.planning.TransportPlanningParameterBrowseViewOTOModel.metadata.transportPlanningParameterListExportPermissionLevel.name
			},
			columns: function () {
				const meta = SDBP.modelGen.admin.planning.TransportPlanningParameterItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_TRANSPORTPLANNINGPARAMETERCODE_NAME_ID,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_TRANSPORTPLANNINGPARAMETERCODE_TOOLTIP_ID,
						metadata: meta.transportPlanningParameterCode,
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_CARMODELCODES_NAME_CARLINE,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_CARMODELCODES_TOOLTIP_CARLINE,
						metadata: meta.carModelCodes,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcComboBox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{carModelCodesStore}'
							},
						},
					}),
					getCol({
						text: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_TRANSSHIPPOINTNAME_NAME_ZIELBHF_,
						tooltip: SDBP.i18n.text.ADMIN_PARAMETER_TRANSPORT_TRANSPORTPLANNINGPARAMETERSUBTAB_COLUMN_TRANSSHIPPOINTNAME_TOOLTIP_ZIELBAHNHOF,
						metadata: meta.transshipPointName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{transshipPointNameStore}'
							},
						},
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transitInDays.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transitInDays.TOOLTIP,
						metadata: meta.transitInDays,
						flex: 1
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transshipInDays.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transshipInDays.TOOLTIP,
						metadata: meta.transshipInDays,
						flex: 1
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transitToDealerInDays.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.transitToDealerInDays.TOOLTIP,
						metadata: meta.transitToDealerInDays,
						flex: 1
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.validSince.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.validSince.TOOLTIP,
						metadata: meta.validSince
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.validUntil.NAME,
						tooltip: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.validUntil.TOOLTIP,
						metadata: meta.validUntil
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.createdAt.NAME,
						metadata: meta.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.createdByUserName.NAME,
						metadata: meta.createdByUserName,
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.changedAt.NAME,
						metadata: meta.changedAt
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.changedByUserName.NAME,
						metadata: meta.changedByUserName,
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.active.NAME,
						metadata: meta.active,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.admin.parameter.transport.transportPlanningParameterSubTab.column.inEffect.NAME,
						metadata: meta.inEffect,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					{
						xtype: 'sdbpAffectedCarGridColumn',
						planningParameterDefinitionType: SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType.constants.TRANSPORT
					}
				]
			}
		}
	]
});