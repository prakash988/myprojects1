/**
 * Financial Approval Base Data Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 21.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsFinancialApprovalBaseDataSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.finance.approval.base.ChangedFinancialApprovalBaseDataITOModel',
		'PSAFS.modelGen.finance.approval.base.NewFinancialApprovalITOModel',
		'PSAFS.utils.SkippableMessageListUtils'
	],

	uses: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'Ext.tip.ToolTip',
		'PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel',
		'PSAFS.view.finance.approval.detail.baseData.availableFA.AvailableFinancialApprovalDialog'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode');

		let params = {},
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'finance/readFinancialApprovalBaseDataForNew.json' : 'finance/readFinancialApprovalBaseData.json';

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = vm.get('customerId');
			params.protocolId = vm.get('protocolId');
			params.protocolRequestId = vm.get('protocolRequestId');
			params.profitabilityStudyId = vm.get('profitabilityStudyId');
			params.sourceFinancialApprovalId = vm.get('sourceFinancialApprovalId');
			params.copySourceFinancialApprovalDocuments = vm.get('copySourceFinancialApprovalDocuments');
		} else {
			params.financialApprovalId = vm.get('financialApprovalId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.finance.approval.base.FinancialApprovalBaseDataOTO} data
				 */
				var data = result.data;

				if (result.success) {

					data.fieldDescriptorList.push({
						fieldName: "financialApprovalCarSegmentList",
						inactive: false,
						mandatory: true,
						message: null,
						recommended: false
					});

					vm.set('financialApprovalBaseDataSubTabRecord', data);
					vm.getStore('financialApprovalCarSegmentStore').loadRawData(data.financialApprovalCarSegmentList);
					vm.getStore('financialApprovalDocumentStore').loadRawData(data.documentList);

					vm.set('customerId', data.customerId);
					vm.set('protocolId', data.protocolId);
					vm.set('protocolRequestId', data.protocolRequestId);
					vm.set('profitabilityStudyId', data.profitabilityStudyId);
					vm.set('isConfidential', data.confidential);
					vm.set('isDelayedProfitabilityStudyDocumentWarning', data.delayedProfitabilityStudyDocumentWarning);


					if (data.tooltipMap) {
						//PSAFSI-2144 we add a tooltip on all components that have its own property "name"   hint: we can add "name" e.g. on fieldSet, fieldContainer, .. ;-)
						let field;
						for (const mapItemKey in data.tooltipMap) {
							field = v.down('[name=' + mapItemKey + ']');
							if (field) {
								if (field.setTooltip) {
									field.setTooltip(data.tooltipMap[mapItemKey]);
									continue;
								}
								if (!field.tip) {
									field.tip = Ext.create('Ext.tip.ToolTip', {
										target: field.getEl(),
										html: data.tooltipMap[mapItemKey]
									});
								} else {
									field.tip.update(data.tooltipMap[mapItemKey]);
								}
							}
						}
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onValidationTriggerFieldChange: function (field, newValue) {
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			this.getViewModel().set('financialApprovalBaseDataSubTabRecord.' + field.getMetadata().name, newValue);
			this.validateFinancialApprovalAttributes(field.getMetadata().name === PSAFS.modelGen.finance.approval.base.FinancialApprovalBaseDataOTOModel.metadata.totalCarCount.name);
		}
	},


	/**
	 * @param {boolean} isTriggerTotalCarCount  (small hack: if the trigger is the totalCarCount field then this "validate" method has to send the "requestedTotalCarCount" field as null
	 */
	validateFinancialApprovalAttributes: function (isTriggerTotalCarCount = false) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.finance.approval.base.FinancialApprovalBaseDataOTO} financialApprovalBaseDataSubTabRecord
			 */
			financialApprovalBaseDataSubTabRecord = vm.get('financialApprovalBaseDataSubTabRecord');

		let params = {
			customerId: vm.get('customerId'),
			mandantId: (financialApprovalBaseDataSubTabRecord.mandant) ? BC.utils.RecordUtils.idOf(financialApprovalBaseDataSubTabRecord.mandant) : null,
			protocolId: vm.get('protocolId'),
			protocolRequestId: vm.get('protocolRequestId'),
			profitabilityStudyId: vm.get('profitabilityStudyId'),
			financialApprovalId: vm.get('financialApprovalId'),
			totalCarCount: financialApprovalBaseDataSubTabRecord.totalCarCount,
			requestedTotalCarCount: financialApprovalBaseDataSubTabRecord.requestedTotalCarCount,
			bevPercentage: financialApprovalBaseDataSubTabRecord.bevPercentage,
			phevPercentage: financialApprovalBaseDataSubTabRecord.phevPercentage,
			protocolFinancingType: BC.utils.RecordUtils.idOf(financialApprovalBaseDataSubTabRecord.financingType) || null,
			additionalF2mMargin: BC.utils.RecordUtils.idOf(financialApprovalBaseDataSubTabRecord.additionalF2mMargin) || null,
			financialApprovalBuybackType: financialApprovalBaseDataSubTabRecord.buybackType,
			averageMonthlyHoldingCost: financialApprovalBaseDataSubTabRecord.averageMonthlyHoldingCost,
			envisagedReturnSince: financialApprovalBaseDataSubTabRecord.envisagedReturnSince,
			envisagedReturnUntil: financialApprovalBaseDataSubTabRecord.envisagedReturnUntil,
			maximalMileage: financialApprovalBaseDataSubTabRecord.maximalMileage,
			minimalRetentionInMonths: financialApprovalBaseDataSubTabRecord.minimalRetentionInMonths
		};

		if (isTriggerTotalCarCount) {
			params.requestedTotalCarCount = null;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/validateFinancialApprovalAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.finance.approval.base.FinancialApprovalValidationResultOTO} data
				 */
				var data = result.data;

				if (result.success) {
					let record = vm.get('financialApprovalBaseDataSubTabRecord');
					Ext.merge(record, data);
					vm.set('financialApprovalBaseDataSubTabRecord', record);
					vm.notify();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},
	/**
	 * Defines HTML for delayedProfitabilityStudyDocumentWarning box
	 * @param {Boolean} isDocumentLoading
	 */
	setDocumentWarningHtml: function (isDocumentLoading = false) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			box = v.lookupReference('delayedProfitabilityStudyDocumentWarning');

		const documentNotLoadedHtml = '<div style="background: red; color: white; font-size: 16px; font-weight: bold; padding: 5px 20px; text-align: center;">' +
				'<p>' + PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.warningText.DEALSHEETLOADED + '</p>' +
				'<p>' + PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.warningText.CANPROCEED + '</p>' +
				'</div>',
			documentLoadingHtml = '<div style="background: yellow; color: black; font-size: 16px; font-weight: bold; padding: 5px 20px; text-align: center;">' +
				'<p >' + PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.warningText.DEALSHEETLOADING + '</p>' +
				'<p >' + PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.warningText.PLEASEWAIT + '</p>' +
				'</div>',
			documentLoadedHtml = '<div style="background: green; color: white; font-size: 16px; font-weight: bold; padding: 5px 20px; text-align: center;">' +
				'<p >' + PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.warningText.DEALSHEETLOADEDSUCCESS + '</p>' +
				'</div>';

		if (!isDocumentLoading) {
			vm.get('financialApprovalDocumentStoreEmpty')
				? box.setHtml(documentNotLoadedHtml)
				: box.setHtml(documentLoadedHtml);
		} else {
			box.setHtml(documentLoadingHtml);
		}
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mode = vm.get('tabMode');

		if (!this.getView().down('form').isValid()) {
			return;
		}

		const isCreate = (mode === BC.utils.BehaviorUtils.modes.create),
			url = (isCreate)
				? 'finance/createFinancialApproval.json'
				: 'finance/modifyFinancialApprovalBaseData.json';

		let params;

		if (isCreate) {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('financialApprovalBaseDataSubTabRecord'), PSAFS.modelGen.finance.approval.base.NewFinancialApprovalITOModel.metadata);
			params.customerId = vm.get('customerId');
			params.protocolId = vm.get('protocolId');
			params.protocolRequestId = vm.get('protocolRequestId');
			params.profitabilityStudyId = vm.get('profitabilityStudyId');
		} else {
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('financialApprovalBaseDataSubTabRecord'), PSAFS.modelGen.finance.approval.base.ChangedFinancialApprovalBaseDataITOModel.metadata);
			params.financialApprovalId = vm.get('financialApprovalId');
		}

		let carSegmentStoreData = vm.getStore('financialApprovalCarSegmentStore').getData().items;
		if (!Ext.isEmpty(carSegmentStoreData)) {
			let carSegmentList = [];
			carSegmentStoreData.forEach((item) => {
				carSegmentList.push(item.getId());
			});
			params.financialApprovalCarSegmentIdList = carSegmentList;
		}

		/**
		 *
		 * @returns {PSAFS.finance.approval.base.FinancialApprovalDocumentOTO[]}
		 */
		const processDocumentList = () => {
			let documentStoreData = vm.getStore('financialApprovalDocumentStore').getData();
			if (documentStoreData.length > 0) {
				let documentList = [];
				documentStoreData.items.forEach((document) => {
					let newDocument = {
						documentId: document.getId(),
						financialApprovalDocumentTypeId: document.get('financialApprovalDocumentType').id
					};
					documentList.push(newDocument);
				});
				return documentList;
			} else {
				return [];
			}
		};

		params.documentList = processDocumentList();

		/**
		 *
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		const saveFn = function (confirmedMessageCodeList = null) {
			params.confirmedMessageCodeList = confirmedMessageCodeList;
			params.documentList = processDocumentList();

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: url,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
				})
				.then(function (result) {

					if (result.success) {
						/**
						 * @type {PSAFS.finance.approval.FinancialApprovalCreationResultOTO} data
						 */
						const data = result.data;

						if (isCreate && data.profitabilityStudyDocument) {
							vm.set('profitabilityStudyDocument', data.profitabilityStudyDocument);
							vm.getStore('financialApprovalDocumentStore').insert(0, data.profitabilityStudyDocument);
						}


						if (data && !data.success) {
							PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), saveFn);
						} else {
							if (isCreate) {
								vm.set('financialApprovalId', data.financialApprovalId);
							}
							vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
							vm.notify();
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
						}
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		};
		saveFn();
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
		vm.notify();
	},

	onCancelEdit: function () {
		const vm = this.getViewModel();
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
						me.getView().up('bcTab').destroy();
					} else {
						vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
					}
				}
			}
		);
	},

	onCloseDialog:

		function () {
			const me = this,
				v = me.getView();
			v.getAddDocumentDialog().hide();
		}

	,

	onAddNewDocumentAttachment: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			financialApprovalNewDocumentRecord = vm.get('financialApprovalNewDocumentRecord');

		let params = {
			documentId: financialApprovalNewDocumentRecord.documentId.id,
			financialApprovalDocumentTypeId: financialApprovalNewDocumentRecord.financialApprovalDocumentType.getId()
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/getFinancialApprovalDocumentForNewDocument.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				var data = result.data;

				if (result.success) {
					vm.getStore('financialApprovalDocumentStore').add(data);
					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
	,

	onAddNewDocumentGridBtn: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('financialApprovalNewDocumentRecord', null);
		v.getAddDocumentDialog().show();
	}
	,

	onRemoveDocumentGridBtn: function () {
		const me = this,
			vm = me.getViewModel(),
			record = vm.get('financialApprovalDocumentSelection');
		vm.getStore('financialApprovalDocumentStore').remove(record);
		vm.set('financialApprovalDocumentSelection', null);
	}
	,

	financialApprovalDocumentTypeRenderer: function (value) {
		if (!Ext.isEmpty(value) && value.hasOwnProperty('text')) {
			return value.text;
		} else {
			return '';
		}
	}
	,

	fileNameRenderer: function (value, metadata, record) {
		if (value) {
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
					docId: record.get('documentId')
				}, true);
			}, null, true);
		}
		return '';
	}
	,

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onConfidentialChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		if (vm.get('tabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
				vm.set('isConfidential', newValue);
				v.lookupReference('responsibleUserCombo').setValue(null);
			}
		}
	}
	,

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onLoadPreviousData: function (component, e) {
		const vm = this.getViewModel(),
			mandantId = BC.utils.RecordUtils.idOf(vm.get('financialApprovalBaseDataSubTabRecord.mandant'));

		if (!mandantId) {
			const mandantField = this.getView().down('bcKeyValueCombo[name=mandant]');
			BC.utils.MessageUtils.showWarning(
				PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.WARRNING_MISSING_MANDANT,
				function () {
					mandantField.focus();
				}
			);
			return;
		}

		this.getView().add({
			xtype: 'psafsAvailableFinancialApprovalDialog',
			viewModel: {
				data: {
					customerId: vm.get('customerId'),
					protocolId: vm.get('protocolId'),
					protocolRequestId: vm.get('protocolRequestId'),
					profitabilityStudyId: vm.get('profitabilityStudyId'),
					mandantId: mandantId
				}
			},
			listeners: {
				select: 'onPreviousDataSelect'
			}
		}).show();
	}
	,

	/**
	 * @param {String} financialApprovalId
	 */
	onPreviousDataSelect: function (financialApprovalId) {
		const me = this,
			vm = this.getViewModel();
		vm.set('sourceFinancialApprovalId', financialApprovalId);

		BC.Msg.confirm(
			PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.confirm.loadPreviousFawAttachments.TITLE,
			PSAFS.i18n.text.view.finance.approval.detail.baseData.FinancialApprovalBaseDataSubTabController.confirm.loadPreviousFawAttachments.MESSAGE,
			function (button) {
				if (button === 'yes') {
					vm.set('copySourceFinancialApprovalDocuments', true);
					me.onRefresh();
				} else {
					vm.set('copySourceFinancialApprovalDocuments', false);
					me.onRefresh();
				}
			}
		);
	}
})
;