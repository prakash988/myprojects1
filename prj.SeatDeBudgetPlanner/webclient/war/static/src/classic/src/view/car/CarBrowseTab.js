/**
 * Car Browse Tab
 *
 * @author marek.svoboda
 * @since 20.09.2021
 */
Ext.define('SDBP.view.car.CarBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.sdbpCarBrowseTab',

	requires: [
		'BC.EnumMetadata',
		'BC.IconClassMap',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.PrimitiveValueCombobox',
		'BC.component.grid.BrowseGridPanel',
		'BC.component.grid.plugin.TransactionSelectionGridPlugin',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.NumberUtils',
		'Ext.button.Button',
		'Ext.toolbar.Fill',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarItemOTOModel',
		'SDBP.view.car.CarBrowseTabController',
		'SDBP.view.car.CarBrowseTabViewModel',
		'SDBP.view.car.CarSelectionDialog',
		'SDBP.view.car.CarSelectionResultDialog',
		'VWG.component.menu.Menu'
	],

	uses: [
		'Ext.grid.column.Check',
		'SDBP.modelGen.car.CarBrowseViewOTOModel',
		'SDBP.view.car.CarBulkModifyDialog'
	],

	lazyItems: [
		{
			xtype: 'sdbpCarSelectionDialog',
			lazyConfigName: 'carSelectionDialog',
		},
		{
			xtype: 'sdbpCarSelectionResultDialog',
			lazyConfigName: 'carSelectionResultDialog'
		},

		{
			xtype: 'sdbpCarBulkModifyDialog',
			lazyConfigName: 'bulkModifyDialog'
		}
	],

	title: SDBP.i18n.text.view.car.carBrowseTab.TITLE,

	viewModel: { type: 'sdbpCarBrowseTabViewModel' },
	controller: 'sdbpCarBrowseTabController',

	bbar: [
		'->',
		BC.component.Button.createButtonDetail({
			handler: 'onBtnDetail',
			disabled: false,
			bind: {
				disabled: '{!selectedRecord}'
			}
		}),
		BC.component.Button.createButtonEdit({
			text: SDBP.i18n.text.view.car.CarBrowseTab.button.BULK_MODIFY,
			handler: 'onBulkModifyOpenDialog',
			hidden: true,
			bind: {
				hidden: '{!carDataBulkModificationEnabled}',
				disabled: '{!bulkModificationEnabled}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			reference: 'carGrid',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			filteringConfig: {
				id: 'carBrowseFilter',
				useEmptyValueFilter: true
			},
			exportConfig: {
				requestConfig: {
					method: 'POST'
				}
			},
			plugins: [
				{
					ptype: 'bcTransactionSelectionGridPlugin',
					id: 'carTransactionSelectionGridPlugin',
					permissionFieldName: SDBP.modelGen.car.CarBrowseViewOTOModel.metadata.carDataBulkModificationPermissionLevel.name,
					checkColumnDataIndex: SDBP.modelGen.car.CarItemOTOModel.metadata.isSelected.name,
					extraParamsName: 'transactionSelectionExtraParams',
					urlStartTransaction: 'car/startCarSelectionTransaction.json',
					urlCloseTransaction: 'car/closeCarSelectionTransaction.json',
					urlSelect: 'car/selectCar.json',
					urlDeselect: 'car/deselectCar.json',
					urlSelectAll: 'car/readSelectAllCarsAsyncProcess.json',
					urlDeselectAll: 'car/readDeleteCarSelectionAsyncProcess.json',
					idPropertyName: 'carId',
					selectAllButton: {
						iconCls: 'icon-button-detailGrid-add',
						text: SDBP.i18n.text.car.CarBrowseTab.SELECT_ALL,
					},
					deselectAllButton: {
						iconCls: 'icon-button-detailGrid-remove',
						text: SDBP.i18n.text.car.CarBrowseTab.DESELECT_ALL,
					},
					buttons: {
						xtype: 'button',
						text: SDBP.i18n.text.text.car.CarBrowseTab.button.UPLOAD_SELECTION,
						hidden: true,
						bind: {
							hidden: '{!carDataBulkModificationEnabled}'
						},
						menu: {
							xtype: 'vwgMenu',
							items: [
								{
									text: SDBP.i18n.text.car.CarBrowseTab.VIN_UPLOAD_SELECTION,
									handler: 'onVinUpload'
								},
								{
									text: SDBP.i18n.text.text.car.CarBrowseTab.COMMISSION_YEAR_AND_NUMBER_UPLOAD_SELECTION,
									handler: 'onCommissionYearAndNumberUpload',
								}
							]
						}
					}
				},
			],
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail',
			},
			columns: function () {
				const metadata = SDBP.modelGen.car.CarItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						xtype: 'checkcolumn',
						metadata: metadata.isSelected,
						sortable: false,
						hidden: true
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.vin.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.vin.TOOLTIP,
						metadata: metadata.vin
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.commissionNumber.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.commissionNumber.TOOLTIP,
						metadata: metadata.commissionNumber
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.commissionYear.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.commissionYear.TOOLTIP,
						metadata: metadata.commissionYear,
						format: BC.utils.NumberUtils.formats.NONE
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carBrand.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carBrand.TOOLTIP,
						metadata: metadata.carBrand,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'car/getAvailableFilterCarBrandListCar.json',
								addEmptyValue: true
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carLineCode.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carLineCode.TOOLTIP,
						metadata: metadata.carLineCode,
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
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carLineName.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carLineName.TOOLTIP,
						metadata: metadata.carLineName
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carModelName.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carModelName.TOOLTIP,
						metadata: metadata.carModelCode
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carModelName.NAME1,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carModelName.TOOLTIP1,
						metadata: metadata.carModelName
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.assignedToCustomer.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.assignedToCustomer.TOOLTIP,
						metadata: metadata.assignedToCustomer,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.customerCategoryCode.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.customerCategoryCode.TOOLTIP,
						metadata: metadata.customerCategoryCode,
						filter: {
							xtype: 'bcPrimitiveValueCombobox',
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							editable: false,
							matchFieldWidth: false,
							bind: {
								store: '{getAvailableFilterCustomerCategoryCodeListStore}'
							}
						}
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.sellingDealerNumber.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.sellingDealerNumber.TOOLTIP,
						metadata: metadata.sellingDealerNumber
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.deliveryDealerNumber.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.deliveryDealerNumber.TOOLTIP,
						metadata: metadata.deliveryDealerNumber
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.supplierDealerNumber.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.supplierDealerNumber.TOOLTIP,
						metadata: metadata.supplierDealerNumber
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.reservedBySeat.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.reservedBySeat.TOOLTIP,
						metadata: metadata.reservedBySeat,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.transshipPointName.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.transshipPointName.TOOLTIP,
						metadata: metadata.transshipPointName,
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
						text: SDBP.i18n.text.view.car.carBrowseTab.column.productionDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.productionDate.TOOLTIP,
						metadata: metadata.productionDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.productionWeek.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.productionWeek.TOOLTIP,
						metadata: metadata.productionWeek
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.produced.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.produced.TOOLTIP,
						metadata: metadata.produced,
						iconMapper: BC.IconClassMap,
						iconOnly: true
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.processingTypeName.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.processingTypeName.TOOLTIP,
						metadata: metadata.processingTypeCode
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carStatusName.TOOLTIP,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carStatusName.TOOLTIP,
						metadata: metadata.carStatusName
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.carNadinActionCodes.TOOLTIP,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.carNadinActionCodes.TOOLTIP,
						metadata: metadata.carNadinActionCodes
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedTransshipPointArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedTransshipPointArrivalDate.TOOLTIP,
						metadata: metadata.calculatedTransshipPointArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.plannedTransshipPointArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.plannedTransshipPointArrivalDate.TOOLTIP,
						metadata: metadata.plannedTransshipPointArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.actualTransshipPointArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.actualTransshipPointArrivalDate.TOOLTIP,
						metadata: metadata.actualTransshipPointArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualTransshipPointArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualTransshipPointArrivalDate.TOOLTIP,
						metadata: metadata.correctedActualTransshipPointArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.currentTransshipPointArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.currentTransshipPointArrivalDate.TOOLTIP,
						metadata: metadata.currentTransshipPointArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedTransshipPointDepartureDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedTransshipPointDepartureDate.TOOLTIP,
						metadata: metadata.calculatedTransshipPointDepartureDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.plannedTransshipPointDepartureDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.plannedTransshipPointDepartureDate.TOOLTIP,
						metadata: metadata.plannedTransshipPointDepartureDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.actualTransshipPointDepartureDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.actualTransshipPointDepartureDate.TOOLTIP,
						metadata: metadata.actualTransshipPointDepartureDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualTransshipPointDepartureDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualTransshipPointDepartureDate.TOOLTIP,
						metadata: metadata.correctedActualTransshipPointDepartureDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.currentTransshipPointDepartureDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.currentTransshipPointDepartureDate.TOOLTIP,
						metadata: metadata.currentTransshipPointDepartureDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.orderDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.orderDate.TOOLTIP,
						metadata: metadata.orderDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.invoiceDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.invoiceDate.TOOLTIP,
						metadata: metadata.invoiceDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedStockArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedStockArrivalDate.TOOLTIP,
						metadata: metadata.calculatedStockArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.plannedStockArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.plannedStockArrivalDate.TOOLTIP,
						metadata: metadata.plannedStockArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.actualStockArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.actualStockArrivalDate.TOOLTIP,
						metadata: metadata.actualStockArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualStockArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.correctedActualStockArrivalDate.TOOLTIP,
						metadata: metadata.correctedActualStockArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.currentStockArrivalDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.currentStockArrivalDate.TOOLTIP,
						metadata: metadata.currentStockArrivalDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.calculatedCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.calculatedCustomerDeliveryDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.expectedCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.expectedCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.expectedCustomerDeliveryDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.plannedCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.plannedCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.plannedCustomerDeliveryDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.reportedCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.reportedCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.reportedCustomerDeliveryDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.actualCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.actualCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.actualCustomerDeliveryDate
					}),
					getCol({
						text: SDBP.i18n.text.view.car.carBrowseTab.column.currentCustomerDeliveryDate.NAME,
						tooltip: SDBP.i18n.text.view.car.carBrowseTab.column.currentCustomerDeliveryDate.TOOLTIP,
						metadata: metadata.currentCustomerDeliveryDate
					})
				];
			}
		}]
});