/**
 * Customer Payment Term Approval Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 25.04.2023
 */
Ext.define('PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPaymentTermApprovalBrowseTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.component.grid.FilterLocalizedEnumCombo',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'BC.utils.StringUtils',
		'Ext.grid.column.Column',
		'PSAFS.IconClassMap',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.view.customer.paymentterm.approval.dialog.CustomerPaymentTermApprovalDetailDialog',
		'PSAFS.view.customer.paymentterm.approval.dialog.CustomerPaymentTermApprovalDialog'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			me = this,
			/** @type {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTO} */
			d = data.data,
			m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel.metadata,
			m_data = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel.metadata;

		vm.set(m.masterCustomerLegalName.name,
			d.masterCustomerLegalName);
		vm.set(m.customerPaymentTermApprovalCode.name,
			d.customerPaymentTermApprovalCode);

		me.pasteFieldMapToData(m_data.authorizationChangedAtFieldMap.name, d.data);
		me.pasteFieldMapToData(m_data.authorizationChangedByUserNameFieldMap.name, d.data);
		me.pasteFieldMapToData(m_data.authorizationCommentFieldMap.name, d.data);
		me.pasteFieldMapToData(m_data.authorizationStateFieldMap.name, d.data);
	},

	pasteFieldMapToData: function (fieldMapName, data) {
		let fieldMap;
		for (let i = 0; i < data.length; i++) {
			fieldMap = data[i][fieldMapName]
			for (let fName in fieldMap) {
				if (fieldMap.hasOwnProperty(fName)) {
					data[i][fName] = data[i][fieldMapName][fName];
				}
			}
		}
	},

	onOpenDetail: function () {
		const me = this,
			vm = me.getViewModel(),
			customerPaymentTermApprovalId = vm.get('customerPaymentTermApprovalId'),
			selectedCustomerPaymentTermApprovalId = vm.get('selectedRecord.customerPaymentTermApprovalId');

		if (customerPaymentTermApprovalId === null && selectedCustomerPaymentTermApprovalId) {
			PSAFS.MainTabPanel.openPaymentTermApprovalBrowseTab(selectedCustomerPaymentTermApprovalId);
		}
	},

	customerPaymentTermApprovalStateRenderer: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		if (Ext.isEmpty(value)) {
			return '';
		}
		if (value.id === PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalState.constants.ACCEPTED.name) {
			metaData.tdStyle = 'color: green';
		} else if (value.id === PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalState.constants.CANCELLED.name) {
			metaData.tdStyle = 'color: red';
		} else if (value.id === PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalState.constants.REFUSED.name) {
			metaData.tdStyle = 'color: red';
		} else if (value.id === PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalState.constants.RUNNING.name) {
			metaData.tdStyle = 'color: #f7ad0a';
		}
		return value.text;
	},

	/**
	 *
	 * @param cmp
	 * @param modifiedColumns
	 * @param {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalGridConfigurationOTO} modificationConfig
	 */
	onBeforeGridReconfigure: function (cmp, modifiedColumns, modificationConfig) {
		const me = this;
		let newColumns = [];
		modificationConfig.authorizationGroupFieldDefinitionList.forEach((authorizationGroupField) => {
			let newGroup = [];

			///** @type {PSAFS.CustomerPaymentTermApprovalAuthorizationCellValueOTOModel} field */
			authorizationGroupField.fieldDefinitionList.forEach((field) => {
				let newColumn = {
					text: field.displayName,
					tooltip: field.tooltip,
					hideable: field.hideable,
					sortable: field.sortable,
					filterable: field.filterable,
					width: field.width,
					metadata: { name: field.systemName, dataType: field.dataType },
					align: 'center',
					cellTooltip: true,
					style: {
						'text-align': 'center'
					},
					flex: 1,
					// filter: {
					// 	xtype: 'bcBooleanCombo',
					// 	iconMapper: PSAFS.IconClassMap,
					// 	addEmptyValue: true
					// },
					renderer: function (value, metaData, record) {
						me.columnFieldDefaultMetadataRender(metaData, record);
						//const dataType = field.dataType;
						const FIELD_TYPES = PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalAuthorizationFieldType.constants;
						let r = '';

						if (value.fieldType === FIELD_TYPES.AUTHORIZATION_COMMENT.name && value.value !== null) {
							if (BC.utils.BehaviorUtils.isEnabled(value.customerPaymentTermApprovalAuthorizationViewingPermissionLevel)) {
								r = '<span style="cursor:pointer;border: 1px solid #d0d0d0;background-color: #83786f; border-radius: 0.4em; color:white; padding: 2px 6px 1px 6px;"><span class="fa fa-eye">&nbsp;</span>Comment</span>';
							} else {
								r = value.value;
							}


						} else if (value.fieldType === FIELD_TYPES.AUTHORIZATION_STATE.name && value.value !== null) {
							if (value.value.hasOwnProperty('text')) {
								r = '<div data-qtip="' + value.value.text + '"><i class="' + PSAFS.IconClassMap.BCnFinancialApprovalAuthorizationState.items[value.value.id].iconClass + '"></i></div>'

								if (BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
									metaData.tdCls += ' bc-editable-cell';
								}
							}
						} else {
							r = value.value;
						}
						return r;
					}
				};

				newColumn.groupText = authorizationGroupField.authorizationGroupName;
				if (field.fieldType == PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalAuthorizationFieldType.constants.AUTHORIZATION_STATE.name) {
					newColumn.metadata.dataType = 'BCnCustomerPaymentTermApprovalAuthorizationState';
					newColumn.iconMapper = PSAFS.IconClassMap;
					newColumn.filter = {
						xtype: 'bcFilterLocalizedEnumCombo',
						enumName: 'BCnCustomerPaymentTermApprovalAuthorizationState',
						addEmptyValue: true,
						editable: false,
						operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
						iconMapper: PSAFS.IconClassMap
					}
				}
				if(field.fieldType == PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalAuthorizationFieldType.constants.AUTHORIZATION_COMMENT.name){
					newColumn.suppressFilterContextMenu = true;
				}

				newGroup.push(BC.utils.ClassicGridUtils.getColumnByType(newColumn));
			});
			let newGroupColumn = {
				xtype: 'gridcolumn',
				text: authorizationGroupField.authorizationGroupName,
				cellTooltip: true,
				minWidth: 220,
				columns: newGroup
			};
			newColumns.push(newGroupColumn);
		});
		modifiedColumns.splice(modifiedColumns.length - 1, 0, ...newColumns);
	},

	leadTimeInDaysRenderer: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		if (Ext.isEmpty(value)) {
			return '';
		}
		return value + ' ' + PSAFS.i18n.text.view.paymentTerm.approval.PaymentTermApprovalBrowseTab.column.leadTimeInDays.DAYS
	},

	columnFieldDefaultMetadataRender: function (metaData, record) {
		const m = PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel.metadata;
		if (record.get(m.customerVatIdentWarning.name) && metaData.column.dataIndex !== PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalItemOTOModel.metadata.customerPaymentTermApprovalState.name) {
			metaData.style += "color: red;"
		}
	},


	defaultColumnRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		return value;
	},

	customerRelationTypeRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		let r = '';
		if (value.text) {
			r = value.text;
		}
		return r;
	},

	dateColumnRender: function (value, metaData, record) {
		this.columnFieldDefaultMetadataRender(metaData, record);
		return BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
	},

	/**
	 * @param {Ext.view.Table} component
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {Ext.data.Model} record
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onGridCellClick: function (view, td, cellIndex, record, tr, rowIndex, e) {
		const gridcolumn = view.ownerCt.getColumnManager().getHeaderAtIndex(cellIndex);
		const me = this;
		/** @type {PSAFS.customer.paymentterm.CustomerPaymentTermApprovalAuthorizationStateCellValueOTO} value */
		const value = record.get(gridcolumn.dataIndex);
		const FIELD_TYPES = PSAFS.EnumMetadata.customer.CustomerPaymentTermApprovalAuthorizationFieldType.constants;

		if (value.fieldType === FIELD_TYPES.AUTHORIZATION_STATE.name && BC.utils.BehaviorUtils.isEnabled(value.modificationPermissionLevel)) {
			if (BC.utils.RecordUtils.idOf(value.value)) {
				const dialog = this.getView().add({
					xtype: 'psafsCustomerPaymentTermApprovalDialog',
					stateCellValue: value,
					dataLabel: gridcolumn.groupText + ' - ' + gridcolumn.text
				});
				dialog.on('datachanged', function () {
					me.onRefresh();
				})
				dialog.show();
			}
		}

		if (value.fieldType === FIELD_TYPES.AUTHORIZATION_COMMENT.name && BC.utils.BehaviorUtils.isEnabled(value.customerPaymentTermApprovalAuthorizationViewingPermissionLevel)) {
			if (BC.utils.RecordUtils.idOf(value.value)) {
				const dialog = this.getView().add({
					xtype: 'psafsCustomerPaymentTermApprovalDetailDialog',
					stateCellValue: value,
					dataLabel: gridcolumn.groupText + ' - ' + gridcolumn.text
				});
				dialog.show();
			}
		}
	}


});