/**
 * Protocol Discount Sub Tab
 *
 * @author petr.darbujan
 * @since 26.10.2020
 */
Ext.define('PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolDiscountSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.FormDialogWindow',
		'BC.component.form.BooleanCombo',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.FilterNumberField',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.grid.column.Action',
		'Ext.grid.column.Action',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.util.Format',
		'PSAFS.ProtocolDiscountInconsistencyIconClassMap',
		'PSAFS.component.Button',
		'PSAFS.component.HeaderContainer',
		'PSAFS.component.protocol.ManualAssignCarModelDialog',
		'PSAFS.component.protocol.ProtocolCarModelDialog',
		'PSAFS.component.protocol.SpecificAssignCarModelDialog',
		'PSAFS.component.protocol.profitability.ProfitabilityStudy',
		'PSAFS.component.protocol.request.ProtocolRequestCreateButton',
		'PSAFS.i18n',
		'PSAFS.modelGen.common.BigDecimalCellValueOTOModel',
		'PSAFS.modelGen.common.IntegerCellValueOTOModel',
		'PSAFS.modelGen.common.StringCellValueOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelModificationInfoOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolDiscountDataOTOModel',
		'PSAFS.view.protocol.detail.discount.ProtocolDiscountCarModelListCellEditing',
		'PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTabController',
		'PSAFS.view.protocol.detail.discount.ProtocolDiscountSubTabViewModel'
	],

	uses: [
		'PSAFS.component.protocol.ManualAssignCarModelDialog'
	],

	viewModel: { type: 'psafsProtocolDiscountSubTabViewModel' },
	controller: /*  */ 'psafsProtocolDiscountSubTabController',

	/**
	 * Fired when a new protocol request has been created
	 * @event newprotocolrequest
	 * @param {PSAFS.protocol.request.ProtocolRequestViewDescriptorOTO} protocolRequest
	 */

	title: PSAFS.i18n.text.DISCOUNT_LINES,

	listeners: {
		render: 'onRefresh',
		//dialogdatachanged: 'carModelOptionAssignmentDialogDataChanged'
	},

	modeHolder: true,
	bind: {
		mode: '{protocolDiscountSubTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			hidden: true,
			bind: {
				permissionLevel: '{protocolDiscountSubTabRecord.protocolDiscountDataModificationPermissionLevel}'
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
		}),
		{
			xtype: 'psafsProtocolRequestCreateButton',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			bind: {
				protocolId: '{protocolId}',
				permissionLevel: '{protocolRequestCreationPermissionLevel}'
			}
		}
	],

	getProtocolCarModelDialog: function () {
		return {
			xtype: 'psafsProtocolCarModelDialog',
			listeners: {
				save: 'onProtocolCarModelDialogSave'
			}
		}
	},


	lazyItems: [
		{
			xtype: 'psafsSpecificAssignCarModelDialog',
			lazyConfigName: 'specificAssignCarModelDialog',
			listeners: {
				save: 'onAssignCarModel'
			}
		},
		{
			xtype: 'psafsManualAssignCarModelDialog',
			lazyConfigName: 'manualAssignCarModelDialog',
			listeners: {
				save: 'onAssignCarModel'
			}
		}
	],

	items: [
		{
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 1590,
			scrollable: true,
			items: [
				{
					xtype: 'psafsProfitabilityStudy',
					bind: {
						profitabilityStudyData: '{profitabilityStudyData}',
						protocolId: '{protocolId}',								//"protocolId" is located in parent vm
						changeTimestamp: '{protocolRecord.changeTimestamp}'   	//"protocolRecord" is located in parent vm
					},
					listeners: {
						'datachanged': 'onRefresh',
					},
					margin: 10

				},
				{
					xtype: 'bcFormPanel',

					bindToRecord: 'protocolDiscountSubTabRecord',
					markEditableFields: true,
					// maxWidth: 1600,
					minHeight: 640,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'fieldset',
							title: PSAFS.i18n.text.DISCOUNT_CONDITIONS,

							items: [
								{
									xtype: 'container',
									bind: {
										hidden: '{protocolCarModelValidityFieldsHidden}'
									},
									layout: {
										type: 'hbox'
									},
									height: 86,
									items: [
										{
											xtype: 'bcRadioGroup',
											fieldLabel: PSAFS.i18n.text.ACCORDING_TO_DISCOUNT_VALIDITY,
											labelWidth: 250,
											vertical: true,
											columns: 1,
											dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
											anchor: '100%',
											defaults: {
												defaultBindProperty: null,
												height: 15
											},
											items: [
												{
													boxLabel: PSAFS.i18n.text.SHOW_ALL,
													reference: 'showAllRadio',
													listeners: {
														change: 'onRadioShowAll'
													}
												},
												{
													boxLabel: PSAFS.i18n.text.SHOW_THOSE_VALID_PER,
													checked: true,
													listeners: {
														change: 'onRadioShowAsPerValidDate'
													}
												},
												{
													boxLabel: PSAFS.i18n.text.VALIDITY_PERIOD,
													listeners: {
														change: 'onRadioValidityPeriod'
													}
												}
											]
										},
										{
											xtype: 'container',
											layout: {
												type: 'vbox'
											},
											items: [
												{
													xtype: 'container',
													height: 25
												},
												{
													xtype: 'container',
													height: 30,
													bind: {
														hidden: '{!dateFieldHidden}'
													}
												},
												{
													xtype: 'bcDateField',
													reference: 'referenceDateField',
													name: 'birthDate',
													metadata: PSAFS.modelGen.protocol.discount.ProtocolDiscountDataOTOModel.metadata.defaultReferenceDate,
													bind: {
														minValue: '{protocolDiscountSubTabRecord.minimalReferenceDate}',
														maxValue: '{protocolDiscountSubTabRecord.maximalReferenceDate}',
														hidden: '{dateFieldHidden}'
													},
													listeners: {
														select: 'onReferenceDateSelect'
													}
												},
												{
													xtype: 'bcKeyValueCombo',
													reference: 'periodCombo',
													queryMode: 'local',
													bind: {
														store: '{availableProtocolPeriodListStore}',
														hidden: '{protocolComboHidden}'
													},
													width: 350,
													listeners: {
														select: 'onValSelect'
														//show: 'onPeriodComboShow'
													}
												}
											]
										},
									]
								},
								{
									xtype: 'psafsHeaderContainer',
									bindToRecord: 'protocolCarModelModificationInfo',
									hidden: true,
									style: 'border: 2px solid gray;',
									height: 50,
									margin: '10 0 20 0',
									bind: {
										hidden: '{!transactionId}'
									},
									layout: {
										type: 'hbox'
									},
									flex: 1,
									items: [
										{
											xtype: 'bcDateField',
											fieldLabel: PSAFS.i18n.text.protocol.detail.discount.modificationInfo.label.NEW_VALID_SINCE,
											metadata: PSAFS.modelGen.protocol.discount.ProtocolCarModelModificationInfoOTOModel.metadata.newValidSince,
											permissionLevel: PSAFS.modelGen.protocol.discount.ProtocolCarModelModificationInfoOTOModel.metadata.newValidSincePermissionLevel,
											fieldStyle: 'font-weight: bold;',
											labelStyle: 'font-weight: bold;',
											labelWidth: 220,
											width: 350
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.protocol.detail.discount.modificationInfo.label.BASE_CONDITION,
											metadata: PSAFS.modelGen.protocol.discount.ProtocolCarModelModificationInfoOTOModel.metadata.protocolBaseConditionName,
											fieldStyle: 'font-weight: bold;',
											labelStyle: 'font-weight: bold;',
											margin: '4 10 0 50',
											labelWidth: 150,
											flex: 1
										},
										{
											xtype: 'bcDisplayField',
											fieldLabel: PSAFS.i18n.text.protocol.detail.discount.modificationInfo.label.VALIDITY,
											defaultBindProperty: null,
											fieldStyle: 'font-weight: bold;',
											labelStyle: 'font-weight: bold;',
											bind: {
												value: '{protocolCarModelModificationInfo_validity}'
											},
											margin: '4 0 0 0',
											labelWidth: 90,
											width: 260
										}
									]
								},
								{
									xtype: 'bcBrowseGridPanel',
									height: 700,
									reference: 'discountConditionBrowseGrid',
									gridConfig: 'later',
									style: {
										border: '1px solid LightGray'
									},
									bind: {
										store: '{protocolDiscountStore}',
										selection: '{protocolDiscountGridSelection}',
										gridConfig: '{gridConfigCode}'
									},
									scrollable: true,
									flex: 1,
									enableLocking: true,
									// lockedGridConfig: {
									// 	scrollable: 'x'
									// },
									pagingConfig: {
										buttons: [
											PSAFS.component.Button.createButtonAddCarModel({
												handler: 'onProtocolDiscountAddClick',
												bind: {
													modeBehavior: '{carModelCreateButtonModeBehavior}'
												}
											}),
											PSAFS.component.Button.createButtonAssignCarModel({
												handler: 'onAssignCarModelBtnClick',
												bind: {
													modeBehavior: '{carModelAssignButtonModeBehavior}'
												}
											}),
											PSAFS.component.Button.createButtonAddingCarModelList({
												handler: 'onAddingCarModelListBtnClick',
												bind: {
													modeBehavior: '{carModelListButtonModeBehavior}'
												}
											})
										],
										prependButtons: true
									},

									plugins: [{
										ptype: 'psafsProtocolDiscountCarModelListCellEditing',
										clicksToEdit: 1,
										listeners: {
											beforeedit: 'onBeforeCellEdit',
											edit: 'onAfterCellEdit',
											canceledit: 'onAfterCellEdit'
										}
									}],

									exportConfig: {
										permissionFieldName: PSAFS.modelGen.protocol.discount.ProtocolCarModelBrowseViewOTOModel.metadata.protocolCarModelListExportPermissionLevel.name
									},

									columns: function () {
										const mItem = PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel.metadata,
											getCol = BC.utils.ClassicGridUtils.getColumnByType;

										return [
											getCol({
												text: PSAFS.i18n.text.DISCOUNT_ID,
												metadata: mItem.protocolId,
												locked: true
											}),
											getCol({
												text: PSAFS.i18n.text.MODEL_ID,
												metadata: mItem.carModelCode,
												//renderer: 'carModelIdRenderer',
												locked: true,
												cellTooltip: true,
											}),
											getCol({
												text: PSAFS.i18n.text.MODEL,
												metadata: mItem.carModelName,
												renderer: 'carModelRenderer',
												locked: true,
												cellTooltip: true,
											}),
											{
												text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY,
												height: 80,
												style: {
													'text-align': 'center'
												},
												columns: [
													getCol({
														text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY_FS,
														metadata: mItem.isFleetSalesInconsistency,
														iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
														iconOnly: true,
														filter: {
															xtype: 'bcBooleanCombo',
															iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
															margin: '2 0 0 0'
														}
													}),
													getCol({
														text: PSAFS.i18n.text.protocolDiscount.grid.column.INCONSISTENCY_PF,
														metadata: mItem.isProfleetsInconsistency,
														iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
														iconOnly: true,
														filter: {
															xtype: 'bcBooleanCombo',
															iconMapper: PSAFS.ProtocolDiscountInconsistencyIconClassMap,
															margin: '2 0 0 0'
														}
													})
												]
											},
											getCol({
												text: PSAFS.i18n.text.NOTE_EQUIPMENT,
												metadata: mItem.carModelComment,
												cellTooltip: true,
												width: 150,
												cellTooltipRenderer: function (value) {
													return Ext.util.Format.nl2br(Ext.isObject(value) ? value.value : value);
												},
												filter: {
													xtype: 'bcTextField',
													filterValueIndex: PSAFS.modelGen.common.StringCellValueOTOModel.metadata.value.name,
													dataType: BC.utils.ComponentConstants.dataTypes.String
												},
												editor: {
													xtype: 'bcTextArea',
													minWidth: 400,
													growMax: 70,
													grow: true
												},
												renderer: 'onColumnRender'

											}),
											getCol({
												text: PSAFS.i18n.text.VOLUME,
												metadata: mItem.carCount,
												cellTooltip: true,
												align: 'center',
												style: 'text-align:left;',
												width: 150,
												filter: {
													xtype: 'bcFilterNumberField',
													filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
													dataType: BC.utils.ComponentConstants.dataTypes.Integer
												},
												editor: {
													xtype: 'bcNumberField',
													fieldStyle: 'text-align:center;',
													minValue: 0,
												},
												renderer: 'onColumnRender'
											}),
											getCol({
												text: PSAFS.i18n.text.VALID_FROM1,
												metadata: mItem.validSince,
												cellTooltip: true,
												width: 100
											}),
											getCol({
												text: PSAFS.i18n.text.VALID_TILL,
												metadata: mItem.validUntil,
												cellTooltip: true,
												width: 100
											}),
											getCol({
												text: PSAFS.i18n.text.DISCOUNT_IN__,
												metadata: mItem.discount,
												cellTooltip: true,
												align: 'center',
												style: 'text-align:left;',
												width: 150,
												filter: {
													xtype: 'bcFilterNumberField',
													allowDecimals: true,
													filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
													dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
												},
												editor: {
													xtype: "bcNumberField",
													fieldStyle: 'text-align:center;',
													decimals: 1,
													minValue: 0,
													maxValue: 99.9
												},
												renderer: 'onDiscountColumnRenderer'
											}),
											getCol({
												text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.label.DISCOUNTAMOUNT,
												metadata: mItem.discountAmount,
												cellTooltip: true,
												align: 'center',
												style: 'text-align:left;',
												width: 150,
												renderer: 'onDiscountAmountColumnRenderer'
											}),
											getCol({
												text: PSAFS.i18n.text.protocol.detail.detailSubTab.column.label.DISCOUNT_TYPE_NAME,
												metadata: mItem.discountType,
												cellTooltip: true,
												filter: {
													xtype: 'bcLocalizedEnumCombo',
													enumName: PSAFS.EnumMetadata.protocol.DiscountType.systemName,
													addEmptyValue: true,
													listConfig: {
														minWidth: 140
													}
												},
												editor: {
													xtype: 'bcLocalizedEnumCombo',
													enumName: PSAFS.EnumMetadata.protocol.DiscountType.systemName,
													forceSelection: true,
													allowBlank: false
												},
												renderer: 'onDiscountTypeColumnRenderer',
												width: 140
											}),
											{
												text: PSAFS.i18n.text.protocol.grid.column.REQUESTEDDEALERRESTMARGIN,
												height: 80,
												style: { 'text-align': 'center' },
												columns: [
													getCol({
														text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.PERCENT,
														tooltip: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.requestedDealerRestMargin.TOOLTIP,
														metadata: mItem.dealerRestMargin,
														cellTooltip: true,
														align: 'center',
														style: { 'text-align': 'center' },
														width: 150,
														filter: {
															xtype: 'bcFilterNumberField',
															allowDecimals: true,
															filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
															dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
														},
														editor: {
															xtype: "bcNumberField",
															fieldStyle: 'text-align:center;',
														},
														renderer: 'dealerRestMarginRenderer'
													}),
													getCol({
														text: PSAFS.i18n.text.protocol.grid.column.requestedDealerRestMargin.AMOUNT,
														tooltip: PSAFS.i18n.text.protocol.detail.request.ProtocolRequestSubTab.requestedDealerRestMarginAmount.TOOLTIP,
														metadata: mItem.dealerRestMarginAmount,
														cellTooltip: true,
														align: 'center',
														style: { 'text-align': 'center' },
														width: 150,
														filter: {
															xtype: 'bcFilterNumberField',
															allowDecimals: true,
															filterValueIndex: PSAFS.modelGen.common.BigDecimalCellValueOTOModel.metadata.value.name,
															dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
														},
														editor: {
															xtype: "bcNumberField",
															fieldStyle: 'text-align:center;',
														},
														renderer: 'dealerRestMarginRendererAmount'
													}),
												]
											},

											{
												text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.label.CARMODELOPTIONCOUNTDOUBLECOLUMN,
												height: 80,
												style: { 'text-align': 'center' },
												columns: [
													getCol({
														text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.CARMODELOPTIONCOUNT,
														tooltip: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.carModelOptionCount.TOOLTIP,
														metadata: mItem.carModelOptionCount,
														renderer: 'carModelOptionCountRenderer',
														align: 'center',
														cellTooltip: true,
														style: { 'text-align': 'center' }
													}),
													getCol({
														text: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.PROTOCOLCARMODELOPTIONCOUNT,
														tooltip: PSAFS.i18n.text.view.protocol.detail.discount.ProtocolDiscountSubTab.column.protocolCarModelOptionCount.TOOLTIP,
														metadata: mItem.protocolCarModelOptionCount,
														renderer: 'carModelOptionCountRenderer',
														align: 'center',
														editor: {},
														cellTooltip: true,
														style: { 'text-align': 'center' }
													})
												]
											},
											getCol({
													text: PSAFS.i18n.text.protocol.detail.detailSubTab.column.label.ESTIMATED_RBCV_PERCENTAGE,
													metadata: mItem.estimatedRbcvPercentage,
													cellTooltip: true,
													width: 150,
													align: 'center',
													style: 'text-align:left;',
													filter: {
														xtype: 'bcFilterNumberField',
														allowDecimals: true,
														filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
														dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
													},
													renderer: function (value) {
														return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
													}
												}
											),
											getCol({
												text: PSAFS.i18n.text.protocol.detail.detailSubTab.column.label.ESTIMATED_RBCV_PER_CAR,
												metadata: mItem.estimatedRbcvPerCar,
												cellTooltip: true,
												width: 150,
												align: 'center',
												style: 'text-align:left;',
												filter: {
													xtype: 'bcFilterNumberField',
													allowDecimals: true,
													filterValueIndex: PSAFS.modelGen.common.IntegerCellValueOTOModel.metadata.value.name,
													dataType: BC.utils.ComponentConstants.dataTypes.BigDecimal
												},
												renderer: function (value, a, row) {
													if (!Ext.isEmpty(row.data) && row.data.profitabilityStudyCurrencySymbol) {
														return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + row.data.profitabilityStudyCurrencySymbol);
													} else {
														return Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL);
													}
												}
											}),
											{
												text: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.label.LCDV_VERSIONS,
												bind: {
													text: '{carModelVersionCountText}'
												},
												height: 80,
												style: { 'text-align': 'center' },
												columns: [
													getCol({
														text: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.CARMODELVERSIONCOUNT,
														tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.carModelVersionCount.TOOLTIP,
														metadata: mItem.carModelVersionCount,
														renderer: 'carModelVersionCountRenderer',
														align: 'center',
														cellTooltip: true,
														style: { 'text-align': 'center' }
													}),
													getCol({
														text: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.PROTOCOLCARMODELVERSIONCOUNT,
														tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.column.protocolCarModelVersionCount.TOOLTIP,
														metadata: mItem.protocolCarModelVersionCount,
														renderer: 'carModelVersionCountRenderer',
														align: 'center',
														editor: {},
														cellTooltip: true,
														style: { 'text-align': 'center' }
													})
												]
											},
											{
												xtype: 'actioncolumn',
												menuText: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.PROFITABILITYSTUDYCARMODELEXISTS,
												text: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.PROFITABILITYSTUDYCARMODELEXISTS,
												dataIndex: mItem.profitabilityStudyCarModelExists.name,
												sortable: false,
												align: 'center',
												width: 160,
												items: [
													{
														tooltip: PSAFS.i18n.text.protocol.detail.discount.ProtocolDiscountSubTab.ProfitabilityStudyCarModelExists.BUTTON,
														handler: 'onProfitabilityStudyCarModelClick',
														isActionDisabled: function (view, rowIndex, colIndex, item, record) {
															if (record.get(mItem.profitabilityStudyCarModelExists.name) && BC.utils.BehaviorUtils.isEnabled(record.get(mItem.protocolCarModelProfitabilityStudyDataViewingPermissionLevel.name))) {
																return false;
															}
															return true;
														},
														getClass: function (value, meta, rec) {
															if (value) {
																return 'fa fa-info-square';
															} else {
																return '';
															}
														}
													}
												]
											},

											getCol({
												text: PSAFS.i18n.text.NOTE__PREMIUM_,
												metadata: mItem.premiumComment,
												cellTooltip: true,
												width: 150,
												cellTooltipRenderer: function (value) {
													return Ext.util.Format.nl2br(Ext.isObject(value) ? value.value : value);
												},
												filter: {
													xtype: 'bcTextField',
													filterValueIndex: PSAFS.modelGen.common.StringCellValueOTOModel.metadata.value.name,
													dataType: BC.utils.ComponentConstants.dataTypes.String
												},
												editor: {
													xtype: 'bcTextArea',
													minWidth: 400,
													growMax: 70,
													grow: true
												},
												renderer: 'onColumnRender'
											}),
											getCol({
												text: PSAFS.i18n.text.STATUS,
												metadata: mItem.state,
												cellTooltip: true,
												width: 100
											}),
											getCol({
												text: PSAFS.i18n.text.OPEN_REQUESTS,
												metadata: mItem.requestCount,
												cellTooltip: true,
												width: 150,
												renderer: function (value, metadata) {
													if (value > 0) {
														metadata.style = "background-color:yellow;";
														return value;
													}
													return value;
												},
												align: 'center'
											}),
											{
												xtype: 'actioncolumn',
												width: 100,
												align: 'center',
												hidden: true,
												bind: {
													hidden: '{actionColumnHidden}'
												},
												items: [
													{
														handler: 'onCarModelModificationClick',
														isActionDisabled: function (view, rowIndex, colIndex, item, record) {
															return !BC.utils.BehaviorUtils.isEnabled(record.get(mItem.carModelModificationPermissionLevel.name));
														},
														getClass: function (v, meta, record) {
															return BC.utils.BehaviorUtils.isEnabled(record.get(mItem.carModelModificationPermissionLevel.name))
																? 'bc-button-edit-icon'
																: '';
														}
													},
													{
														handler: 'onCarModelRemovalClick',
														isActionDisabled: function (view, rowIndex, colIndex, item, record) {
															return !BC.utils.BehaviorUtils.isEnabled(record.get(mItem.carModelRemovingPermissionLevel.name));
														},
														getClass: function (v, meta, record) {
															return BC.utils.BehaviorUtils.isEnabled(record.get(mItem.carModelRemovingPermissionLevel.name))
																? 'bc-button-detailGrid-remove-icon'
																: '';
														}
													}
												]

											}
										]
									}
								}
							]
						}
					]
				}
			]
		}
	]
});