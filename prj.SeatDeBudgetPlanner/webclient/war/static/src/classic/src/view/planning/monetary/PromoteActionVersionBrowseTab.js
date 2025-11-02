/**
 * PromoteActionVersionBrowseTab
 *
 * @author priyanka.khatawate
 * @since 23-09-2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionVersionBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpPromoteActionVersionBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterDateField',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.NumberUtils',
		'Ext.toolbar.Fill',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionVersionItemOTOModel',
		'SDBP.view.planning.monetary.PromoteActionDetailTab',
		'SDBP.view.planning.monetary.PromoteActionVersionBrowseTabController',
		'SDBP.view.planning.monetary.PromoteActionVersionBrowseTabViewModel'
	],

	viewModel: { type: 'sdbpPromoteActionVersionBrowseTabViewModel' },
	controller: /*  */ 'sdbpPromoteActionVersionBrowseTabController',
	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
			handler: 'onButtonDetail',
			disabled: false,
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],
	title: SDBP.i18n.text.PLANUNGS_VERIONEN,
	listeners: {
		activate: 'onActivateRefresh'
	},
	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: SDBP.EnumMetadata.grid.PromoteActionVersionGridViewType.constants.DEFAULT.name,
			bind: {
				gridConfig: '{gridConfigCode}',
				store: '{promoteActionVersionGridStore}',
				selection: '{selectedRecord}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onButtonDetail'
			},
			columns: function () {
				var otof = SDBP.modelGen.planning.monetary.action.PromoteActionVersionItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: SDBP.i18n.text.NAME_FORDERAKTION,
						tooltip: SDBP.i18n.text.NAME_FORDERAKTION,
						metadata: otof.promoteActionName
					}),
					getCol({
						text: SDBP.i18n.text.CODE_FORDERAKTION,
						tooltip: SDBP.i18n.text.CODE_FORDERAKTION,
						metadata: otof.promoteActionCode
					}),
					getCol({
						text: SDBP.i18n.text.VERSION,
						tooltip: SDBP.i18n.text.VERSION_DER_FORDERAKTION,
						metadata: otof.versionNumber,
						filter: {
							xtype: 'bcNumberField',
							minValue: 1,
							maxValue: 999,
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.STATUS,
						tooltip: SDBP.i18n.text.STATUS_DER_VERSION,
						metadata: otof.promoteActionVersionState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionVersionState.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.PLANUNGSJAHR,
						tooltip: SDBP.i18n.text.PLANUNGSJAHR,
						metadata: otof.year,
						format: BC.utils.NumberUtils.formats.NONE,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							bind: {
								store: '{planningYearListStore}'
							},
							addEmptyValue: true,
							getSubmitValue: function () {
								if (this.getValue()) {
									return parseInt(this.getValue());
								}
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.TYP_FORDERUNG,
						tooltip: SDBP.i18n.text.TYP_FORDERAKTION,
						metadata: otof.promoteActionTypeGroupName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							matchFieldWidth: false,
							bind: {
								store: '{promoteActionTypeGroupNameStore}'
							},
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.DETAILTYP_FORDERUNG,
						tooltip: SDBP.i18n.text.DETAILTYP_FORDERAKTION,
						metadata: otof.promoteActionTypeName,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							matchFieldWidth: false,
							bind: {
								store: '{promoteActionTypeNameStore}'
							},
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.BASIS_VOLUMENPLANUNG,
						tooltip: SDBP.i18n.text.BASIS_VOLUMENPLANUNG,
						metadata: otof.dataSourceType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.DataSourceType.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERKAUFSART,
						tooltip: SDBP.i18n.text.VERKAUFSART,
						metadata: otof.salesType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionSalesType.systemName,
							addEmptyValue: true
						}

					}),
					getCol({
						text: SDBP.i18n.text.CARLINECODE,
						tooltip: SDBP.i18n.text.CARLINECODE,
						metadata: otof.carModelCodes,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{getAvailableFilterCarModelCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.VERTRIEBSKANAL,
						tooltip: SDBP.i18n.text.VERTRIEBSKANAL,
						metadata: otof.customerCategoryCodes,
						cellTooltip: true,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							bind: {
								store: '{getAvailableFilterCustomerCategoryCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN,
						tooltip: SDBP.i18n.text.AKTIONSKENNZEICHEN_NADIN,
						metadata: otof.externalActionNames,
						cellTooltip: true

					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_VON,
						tooltip: SDBP.i18n.text.VERSION_GULTIG_VON,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: otof.validSince
					}),
					getCol({
						text: SDBP.i18n.text.GULTIG_BIS,
						tooltip: SDBP.i18n.text.VERSION_GULTIG_BIS,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: otof.validUntil
					}),
					getCol({
						text: SDBP.i18n.text.VOLUMEN_GEPLANT,
						tooltip: SDBP.i18n.text.GEPLANTES_VOLUMEN_FUR_DIE_FORDERAKTION__VERSIONSABHANGIG,
						metadata: otof.plannedAmount

					}),
					getCol({
						text: SDBP.i18n.text.BUDGET_GEPLANT,
						tooltip: SDBP.i18n.text.GEPLANTES_BUDGET_FUR_DIE_FORDERAKTION,
						metadata: otof.plannedBudget

					}),
					getCol({
						text: SDBP.i18n.text.STATUS_BUDGETPLANUNG,
						tooltip: SDBP.i18n.text.STATUS_BUDGETPLANUNG,
						metadata: otof.budgetSectionState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionSectionState.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.BUDGETPLANUNG_ERTEILTE_FREIGABEN,
						tooltip: SDBP.i18n.text.BUDGETPLANUNG_ERTEILTE_FREIGABEN,
						metadata: otof.budgetApprovedByUserRoles,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.system.UserRole.systemName,
							addEmptyValue: true,
							editable: false
						}
					}),
					getCol({
						text: SDBP.i18n.text.BUDGETPLANUNG_OFFENE_FREIGABE,
						tooltip: SDBP.i18n.text.BUDGETPLANUNG_OFFENE_FREIGABE,
						metadata: otof.budgetApprovalPendingByUserRoles,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.system.UserRole.systemName,
							addEmptyValue: true,
							editable: false
						}
					}),
					getCol({
						text: SDBP.i18n.text.STATUS_AKTIONSBEDINGUNGEN,
						tooltip: SDBP.i18n.text.STATUS_AKTIONSBEDINGUNGEN,
						metadata: otof.tocSectionState,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.planning.monetary.PromoteActionSectionState.systemName,
							addEmptyValue: true
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSBEDINGUNGEN_ERTEILTE_FREIGABEN,
						tooltip: SDBP.i18n.text.AKTIONSBEDINGUNGEN_ERTEILTE_FREIGABEN,
						metadata: otof.tocApprovedByUserRoles,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.system.UserRole.systemName,
							addEmptyValue: true,
							editable: false
						}
					}),
					getCol({
						text: SDBP.i18n.text.AKTIONSBEDINGUNGEN_OFFENE_FREIGABEN,
						tooltip: SDBP.i18n.text.AKTIONSBEDINGUNGEN_OFFENE_FREIGABEN,
						metadata: otof.tocApprovalPendingByUserRoles,
						cellTooltip: true,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: SDBP.EnumMetadata.system.UserRole.systemName,
							addEmptyValue: true,
							editable: false
						}
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_DURCH,
						tooltip: SDBP.i18n.text.ERSTELLT_DURCH,
						metadata: otof.createdByUserName
					}),
					getCol({
						text: SDBP.i18n.text.ERSTELLT_AM,
						tooltip: SDBP.i18n.text.ERSTELLT_AM,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: otof.createdAt
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_DURCH,
						tooltip: SDBP.i18n.text.GEANDERT_DURCH,
						metadata: otof.changedByUserName
					}),
					getCol({
						text: SDBP.i18n.text.GEANDERT_AM,
						tooltip: SDBP.i18n.text.GEANDERT_AM,
						filter: {
							xtype: 'bcFilterDateField',
							format: BC.utils.DateUtils.formats.DATE_ONLY
						},
						metadata: otof.changedAt
					})
				]
			}
		}
	],
	getPromoteActionDetailConfig: function () {
		return { xtype: 'sdbpPromoteActionDetailTab' };
	}
});
