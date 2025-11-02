/**
 * ContactDetailTabController
 *
 * @author Sreeraj Rajappan
 * @since 27-12-2017
 */
Ext.define('PSAFS.view.contact.ContactDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContactDetailTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.TabUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ChangedContactITOModel',
		'PSAFS.modelGen.contact.ContactDetailOTOModel',
		'PSAFS.modelGen.contact.NewContactForModificationOTOModel'
	],

	onRender: function () {
		// Make sure all the required formulae are evaluated first
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			mode = vm.get('contactDetailTabMode'),
			contactStartTimeField = v.lookupReference('startTimeField'),
			contactEndTimeField = v.lookupReference('endTimeField'),
			contactTypeContainer = v.lookupReference('contactTypeContainer'),
			contactTypeItems = contactTypeContainer.items.items,
			params = {
				dataId: vm.get('dataId'),
				resolveOtherMandantCustomerLink: vm.get('resolveOtherMandantCustomerLink'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'contact/readContactDetail.json',
				tContext: vm.get('tContext'),
				viewModel: vm.get,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.contact.ContactDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

						/* HPTASK simon.kohout 25.05.2020 16:14 temp. solution. this way we do not have to take in considaration that these date are strings... - so it should be possible to remove all handling of these situations */
						data.contactStartDate = data.contactStartDate ? Ext.Date.parse(data.contactStartDate, BC.utils.ComponentConstants.dateFormat.server, true) : data.contactStartDate;
						data.contactEndDate = data.contactEndDate ? Ext.Date.parse(data.contactEndDate, BC.utils.ComponentConstants.dateFormat.server, true) : data.contactEndDate;

						vm.set('contactDetailData', data);
						vm.set('mandantContext', result.userContext);

						vm.set('customerId', data.customerId);
						vm.set('dealerId', data.dealerId);

						vm.set(PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactModificationPermissionLevel.name, data.contactModificationPermissionLevel);
						vm.set(PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactDeletionPermissionLevel.name, data.contactDeletionPermissionLevel);
						vm.set(PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.customerVieiwingPermissionLevel.name, data.customerVieiwingPermissionLevel);
						vm.set(PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.plannedContactClosingPermissionLevel.name, data.plannedContactClosingPermissionLevel);
						vm.set(PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactReportGenerationPermissionLevel.name, data.contactReportGenerationPermissionLevel);

						for (var i = 1; i < contactTypeItems.length; i++) {
							var btnId = Ext.isObject(contactTypeItems[i].contactType) ? contactTypeItems[i].contactType.name : null,
								contactTypeId = Ext.isObject(data.contactType) ? data.contactType.id : data.contactType;

							contactTypeItems[i].setTooltip(Ext.isObject(contactTypeItems[i].contactType) ? contactTypeItems[i].contactType.name : contactTypeItems[i].contactType);

							if (!contactTypeItems[i].getHidden() && mode === BC.utils.BehaviorUtils.modes.view) {
								contactTypeItems[i].setHidden(true);
							}

							if (btnId === contactTypeId) {
								contactTypeItems[i].setHidden(false);
								contactTypeItems[i].toggle(true);
							}
						}

						var contactStateId = Ext.isObject(data.contactState) ? data.contactState.id : null;
						contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ?
							contactEndTimeField.allowBlank = false : contactEndTimeField.allowBlank = true;

						if (typeof data.contactStartDate === "string") {
							var startDate = data.contactStartDate.split(' ')[1];

							vm.set('startDate', startDate.substring(0, startDate.length - 3));
							contactStartTimeField.setValue(startDate.substring(0, startDate.length - 3));
							contactStartTimeField.setRawValue(startDate.substring(0, startDate.length - 3));
						} else {
							vm.set('startDate', data.contactStartDate);
							contactStartTimeField.setValue(data.contactStartDate);
							//contactStartTimeField.setRawValue(data.contactStartDate);
						}


						if (typeof data.contactEndDate === "string") {
							var endDate = data.contactEndDate.split(' ')[1];

							contactEndTimeField.setValue(endDate.substring(0, endDate.length - 3));
							contactEndTimeField.setRawValue(endDate.substring(0, endDate.length - 3));
						} else {
							contactEndTimeField.setValue(data.contactEndDate);
							//contactEndTimeField.setRawValue(data.contactEndDate);
						}

						var cls = result.userContext === 'C' ? 'blueBg' : 'redBg';

						vm.set('biMarkeCls', cls);
						vm.set('otherMandantCustomerLink', data.otherMandantCustomerLink);

						vm.notify();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {

		var v = this.getView();

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	},

	onContactStartDateTimeChange: function (c, newVal) {
		var v = this.getView(),
			vm = this.getViewModel(),
			startDate = vm.get('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactStartDate.name),
			endDate = vm.get('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactEndDate.name);

		if (typeof startDate === "string") {
			var dateArray = startDate.split(' '),
				dateProps = dateArray[0].split('.');

			startDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		} else {
			startDate = new Date(startDate);
		}

		if (newVal && startDate) {
			startDate.setHours(newVal.getHours());
			startDate.setMinutes(newVal.getMinutes());
			startDate.setSeconds(newVal.getSeconds());
		}

		if (endDate && startDate > endDate) {
			v.lookupReference('endTimeField').setValidation(false);
			v.lookupReference('endTimeField').markInvalid(true);
		}

		vm.set('startDate', startDate);
		vm.set('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactStartDate.name, c.parseDate(startDate));
	},

	onContactEndDateTimeChange: function (c, newVal) {
		var vm = this.getViewModel(),
			startDate = vm.get('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactStartDate.name);

		if (typeof startDate === "string") {
			var dateArray = startDate.split(' '),
				dateProps = dateArray[0].split('.');

			startDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		}

		if (newVal && startDate) {
			newVal.setFullYear(startDate.getFullYear());
			newVal.setMonth(startDate.getMonth());
			newVal.setDate(startDate.getDate());
		}
		c.setValidation(true);
		vm.set('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactEndDate.name, c.parseDate(newVal));
	},

	onEdit: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			contactTypeContainer = v.lookupReference('contactTypeContainer'),
			contactTypeItems = contactTypeContainer.items.items;

		for (var i = 1; i < contactTypeItems.length; i++) {

			if (contactTypeItems[i].getHidden()) {
				contactTypeItems[i].setHidden(false);
			}
		}
		vm.set('contactDetailTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {},
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} data
			 */
			contactDetailData = vm.get('contactDetailData'),
			contactId = contactDetailData.contactId;

		params.contactId = contactId;
		params.mandantContext = vm.get('mandantContext');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'contact/deleteContact.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {
						if (result.success) {
							BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

								if (v.hasListener('datachanged')) {
									v.fireEvent('datachanged');
								}

								v.destroy();
							});
						}

					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			form = v.down('bcFormPanel'),
			params = me.createContactRequestParams(),
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData'),
			/**
			 * @type {PSAFS.common.OtherMandantDataLinkOTO} otherMandantCustomerLink
			 */
			otherMandantCustomerLink = contactDetailData.otherMandantCustomerLink,
			isClosedContactBtnClick = vm.get('isClosedContactBtnClick'),
			psafsContactPartnerListStore = v.down('psafsContactPartnerListSubTab').down('bcGridPanel').getStore(),
			contactPartnerRecords = (psafsContactPartnerListStore.getData().getSource() || psafsContactPartnerListStore.getData()).getRange(),
			contactPartnerList = [],
			contactProtocolGridStore = v.down('psafsContactProtocolListSubTab').down('bcGridPanel').getStore(),
			contactProtocolRecords = (contactProtocolGridStore.getData().getSource() || contactProtocolGridStore.getData()).getRange(),
			contactProtocolList = [],
			contactDocumentsGridStore = v.down('psafsContactDocumentsSubTab').down('bcGridPanel').getStore(),
			contactDocumentsRecords = (contactDocumentsGridStore.getData().getSource() || contactDocumentsGridStore.getData()).getRange(),
			contactDocumentsList = [],
			url = 'contact/updateContact.json',
			ito = PSAFS.modelGen.contact.ChangedContactITOModel;

		if (!me.validateSubTabs()) {
			var msgObject = {};
			msgObject.type = BC.utils.MessageUtils.types.WARNING;
			msgObject.msg = PSAFS.i18n.text.contact.dialog.text.SUBTAB_VALIDATION_TEXT;
			BC.utils.MessageUtils.showMsgBox(msgObject);
			return;
		}

		for (var i = 0; i < contactPartnerRecords.length; i++) {

			/**
			 * @type {PSAFS.contact.ContactParticipantOTO} contactPartnerData
			 */
			var contactPartnerData = contactPartnerRecords[i].getData();
			if (contactPartnerData.participating) {

				contactPartnerList.push({
					contactPersonId: contactPartnerData.contactPersonId,
					contactParticipantType: contactPartnerData.contactParticipantType
				});
			}
		}

		for (var j = 0; j < contactProtocolRecords.length; j++) {
			var contactProtocolData = contactProtocolRecords[j].getData();
			contactProtocolList.push(contactProtocolData);
		}

		for (var k = 0; k < contactDocumentsRecords.length; k++) {
			var contactDocumentsData = contactDocumentsRecords[k].getData();
			contactDocumentsData.documentId = Ext.isObject(contactDocumentsData.document) ? contactDocumentsData.document.id : contactDocumentsData.document;
			contactDocumentsList.push(contactDocumentsData);
		}

		delete params.contactParticipantList;
		delete params.contactProtocolList;
		delete params.contactDocumentList;

		params.contactParticipantList = contactPartnerList;
		params.contactProtocolList = contactProtocolList;
		params.contactDocumentList = contactDocumentsList;

		if (!me.isFormValid(form)) {
			BC.utils.MessageUtils.showFormIsInvalid();
			//force timefield to show invalid error after closing the dialog
			if (!v.lookupReference('endTimeField').getValidation()) {
				v.lookupReference('endTimeField').markInvalid(true);
			}
			return;
		}

		v.setLoading(true);

		if (!BC.utils.TabUtils.isValid(v)) {
			v.setLoading(false);
			return;
		}

		var validationResult = BC.utils.RecordUtils.validateByTO(params, ito);

		if (validationResult.isValid) {

			BC.utils.RequestUtils
				.ajax({
					url: url,
					params: BC.utils.RequestUtils.encodeRequestParams(params),
					tContext: vm.get('tContext'),
					method: 'POST',
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					if (result.success) {
						/**
						 * @type {PSAFS.contact.ContactModificationResultOTO} data
						 */
						var data = result.data;

						var state = Ext.isObject(contactDetailData.contactState) ? contactDetailData.contactState.id : contactDetailData.contactState;

						if (contactDetailData.contactOtherMandantLinkingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name
							&& state === PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.CLOSED.name
							&& (vm.get('contactDetailTabMode') === BC.utils.BehaviorUtils.modes.create || vm.get('isClosedContactBtnClick'))) {

							var customerData = otherMandantCustomerLink.linkedData,
								otherMandant = otherMandantCustomerLink.mandant;

							Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, Ext.String.format(PSAFS.i18n.text.customer.msg.COPYCONTACT,
								customerData.customerName, otherMandant.text, customerData.dealerNumber),
								function (button) {
									if (button === 'yes') {

										v.setLoading();

										BC.utils.RequestUtils
											.ajax({
												url: 'contact/copyContact.json',
												params: {
													contactId: contactDetailData.contactId
												}
											})
											.then(function (result) {

												if (result.success) {
													/**
													 * @type {PSAFS.contact.ContactCopyingAndLinkingResultOTO} data
													 */
													var data = result.data;

													me.onOpenContactDetailTab(data.contactId, data.otherMandantContactLink);
													me.onCreateNextPlannedContact();
												}
											}).always(v.setLoading.bind(v, false))
											.done();
									} else {
										me.onCreateNextPlannedContact();
									}
								}, this);
						} else {
							me.onCreateNextPlannedContact();
						}

						if (data.copyAndLinkContactDataWithOtherMandantPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
							var copyParams = {};
							copyParams.contactId = contactDetailData.contactId;
							copyParams.contactParticipantList = data.newContactParticipantIdList;
							copyParams.contactProtocolList = data.newContactProtocolIdList;
							copyParams.contactDocumentList = data.newContactDocumentIdList;


							Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
								PSAFS.i18n.text.contact.text.COPYCONTACTDATA2
								, function (btn) {

									if (btn === 'yes') {
										v.setLoading();

										BC.utils.RequestUtils
											.ajax({
												url: 'contact/copyContactData.json',
												params: BC.utils.RequestUtils.encodeRequestParams(copyParams)
											})
											.then(function (result) {
												/**
												 * @type {PSAFS.contact.ContactCopyingAndLinkingResultOTO} data
												 */
												var data = result.data,
													otherMandantDataLinkList = data.otherMandantContactLinks && data.otherMandantContactLinks.otherMandantDataLinkList;

												if (result.success) {
													PSAFS.CustomerLinkUtils.resolveMandantDataLinks(otherMandantDataLinkList, 'CONTACT', v);
												}
											}).always(v.setLoading.bind(v, false))
											.done();

										if (isClosedContactBtnClick) {
											BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.msg.CREATENEXTPLANNEDCONTACT, function (button) {
												if (button === 'yes') {
													me.onLoadCreateContact(contactDetailData.contactId);
												}
											}, this);
										}
									}
								});
						}

						if (v.hasListener('dataChanged')) {
							v.fireEvent('dataChanged');
						}
						me.onRefresh();
						v.down('psafsContactPartnerListSubTab').lookupViewModel().set('contactParticipantList', []);
						v.refreshMode();
					} else {
						BC.utils.MessageUtils.showRequestResult(result);
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		} else {
			BC.utils.MessageUtils.showFormIsInvalid({ mandantContext: vm.get('mandantContext') });
		}

		vm.set('contactDetailTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.notify();
	},

	validateSubTabs: function () {
		var me = this,
			v = me.getView(),
			contactPartnerListSubTab = v.down('psafsContactPartnerListSubTab'),
			contactProtocolListSubTab = v.down('psafsContactProtocolListSubTab'),
			contactDocumentsSubTab = v.down('psafsContactDocumentsSubTab'),
			customerContactPersonDialog = contactPartnerListSubTab.getCustomerContactPersonDialog(),
			addContactParticipantDialog = contactPartnerListSubTab.getAddContactParticipantDialog(),
			dealerContactPersonDetailDialog = contactPartnerListSubTab.getDealerContactPersonDetailDialog(),
			contactProtocolDialog = contactProtocolListSubTab.getContactProtocolDialog(),
			documentDialog = contactDocumentsSubTab.getDocumentDialog();

		return customerContactPersonDialog.hidden &&
			addContactParticipantDialog.hidden &&
			dealerContactPersonDetailDialog.hidden &&
			contactProtocolDialog.hidden &&
			documentDialog.hidden

	},

	onCreateNextPlannedContact: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData'),
			isClosedContactBtnClick = vm.get('isClosedContactBtnClick');

		if (isClosedContactBtnClick) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.msg.CREATENEXTPLANNEDCONTACT, function (button) {
				if (button === 'yes') {
					PSAFS.MainTabPanel.setActiveTab(v);
					me.onLoadCreateContact(contactDetailData.contactId);
				}
			}, this);
		}
		vm.set('isClosedContactBtnClick', false);
		vm.set('contactDetailTabMode', BC.utils.BehaviorUtils.modes.view);
		v.setLoading(false);
	},

	createContactRequestParams: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData'),
			/**
			 * @type {PSAFS.contact.ChangedContactITO} params
			 */
			params = {},
			contactStartTimeField = v.lookupReference('startTimeField'),
			contactEndTimeField = v.lookupReference('endTimeField'),
			contactStartDate = contactDetailData.contactStartDate,
			startTime = contactStartTimeField.getValue(),
			endTime = contactEndTimeField.getValue(),
			participantList = contactDetailData.contactParticipantList,
			contactParticipantList = v.down('psafsContactPartnerListSubTab').lookupViewModel().get('contactParticipantList');

		for (var i = 0; i < participantList.length; i++) {
			/**
			 * @type {PSAFS.contact.ContactParticipantOTO}
			 */
			var contactParticipant = participantList[i],
				participant = {};

			if (contactParticipant.participating && contactParticipant.contactParticipantType === PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CONTACT_PERSON.name) {
				participant.contactParticipantType = contactParticipant.contactParticipantType;
				participant.contactPersonId = contactParticipant.contactPersonId;

				contactParticipantList.push(participant);
			}
		}

		if (typeof contactStartDate === "string") {
			var dateArray = contactStartDate.split(' '),
				dateProps = dateArray[0].split('.');

			contactStartDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		}

		startTime.setFullYear(contactStartDate.getFullYear());
		startTime.setMonth(contactStartDate.getMonth());
		startTime.setDate(contactStartDate.getDate());

		if (endTime) {
			endTime.setFullYear(contactStartDate.getFullYear());
			endTime.setMonth(contactStartDate.getMonth());
			endTime.setDate(contactStartDate.getDate());
		}

		params.contactId = contactDetailData.contactId;
		params.changeTimestamp = contactDetailData.changeTimestamp;
		params.contactCategoryId = Ext.isObject(contactDetailData.contactCategory) ? contactDetailData.contactCategory.id : contactDetailData.contactCategory;
		params.contactDocumentList = contactDetailData.contactDocumentList;
		params.contactStartDate = startTime;
		params.contactEndDate = endTime;
		params.contactParticipantList = contactParticipantList;
		params.contactProtocolList = contactDetailData.contactProtocolList;
		params.contactState = Ext.isObject(contactDetailData.contactState) ? contactDetailData.contactState.id : contactDetailData.contactState;
		params.contactType = Ext.isObject(contactDetailData.contactType) ? contactDetailData.contactType.id : contactDetailData.contactType;
		params.isConfidential = !!contactDetailData.isConfidential;
		params.responsibleUserId = Ext.isObject(contactDetailData.responsibleUser) ? contactDetailData.responsibleUser.id : contactDetailData.responsibleUser;
		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onLoadCreateContact: function (contactId) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getNewContactDialog(),
			dlgVm = dlg.lookupViewModel(),
			contactEndTimeField = dlg.lookupReference('contactEndTimeField'),
			contactStartTimeField = dlg.lookupReference('contactStartTimeField'),
			contactTypeContainer = dlg.lookupReference('contactTypeContainer'),
			contactTypeItems = contactTypeContainer.items.items,
			params = {};

		dlg.setTitle(PSAFS.i18n.text.contact.dialog.title.CONTACTCREATION + " - " + BC.i18n.text.common.btn.neu.LABEL);
		dlg.setLoading(true);
		dlg.getForm().reset();
		dlg.parentView = v;
		dlg.show();

		params.contactId = contactId;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'contact/readContactForModification.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.contact.NewContactForModificationOTO}
				 */
				var data = result.data;

				if (result.success && data) {

					var contactStateModificationPermissionName = PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStateModificationPermissionLevel.name,
						contactTargetModificationPermissionName = PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactTargetModificationPermissionLevel.name;

					vm.set('dialogRecord', data);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);
					vm.set(contactStateModificationPermissionName, data.contactStateModificationPermissionLevel);
					vm.set(contactTargetModificationPermissionName, data.contactTargetModificationPermissionLevel);

					dlgVm.set('isContactTargetTypeDisabled', false);
					dlgVm.set('isDealerComboDisabled', false);
					dlgVm.set('isCustomerComboDisabled', false);
					dlgVm.set('isContactStateDisabled', true);

					var contactStateId = Ext.isObject(data.contactState) ? data.contactState.id : null;
					contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ?
						contactEndTimeField.allowBlank = false : contactEndTimeField.allowBlank = true;


					var startTime = data.contactStartDate.split(' ')[1];
					contactStartTimeField.setValue(startTime.substring(0, startTime.length - 3));
					vm.set('startTime', startTime.substring(0, startTime.length - 3));

					contactEndTimeField.rawValue = null;
					contactEndTimeField.lastValue = null;	//reset method doesn't clear previously selected value
					contactEndTimeField.cleanupField();
					contactEndTimeField.validate();

					for (var i = 1; i < contactTypeItems.length; i++) {

						var btnId = Ext.isObject(contactTypeItems[i].contactType) ? contactTypeItems[i].contactType.name : null,
							contactTypeId = Ext.isObject(data.contactType) ? data.contactType.id : data.contactType;

						if (btnId === contactTypeId) {
							contactTypeItems[i].toggle(true);
						}
					}

					// Synchronously evaluate the permission formulae before mode binding
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createContactDialogIto: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.contact.NewContactForModificationOTO}
			 */
			data = vm.get('dialogRecord'),
			/**
			 * @type {PSAFS.contact.NewContactITO} params
			 */
			params = {},
			dealerId = null,
			customerId = null,
			contactTargetType = Ext.isObject(data.contactTargetType) ? data.contactTargetType.id : data.contactTargetType,
			contactStartTimeField = v.lookupReference('contactStartTimeField'),
			contactEndTimeField = v.lookupReference('contactEndTimeField'),
			contactStartDate = data.contactStartDate,
			startTime = contactStartTimeField.getValue(),
			endTime = contactEndTimeField.getValue();

		if (typeof contactStartDate === "string") {
			var dateArray = contactStartDate.split(' '),
				dateProps = dateArray[0].split('.');

			contactStartDate = new Date(dateProps[2], dateProps[1] - 1, dateProps[0]);
		}

		startTime.setFullYear(contactStartDate.getFullYear());
		startTime.setMonth(contactStartDate.getMonth());
		startTime.setDate(contactStartDate.getDate());

		if (endTime) {
			endTime.setFullYear(contactStartDate.getFullYear());
			endTime.setMonth(contactStartDate.getMonth());
			endTime.setDate(contactStartDate.getDate());
		}

		if (Ext.isObject(data)) {

			params.contactStartDate = startTime;
			params.contactType = data.contactType;
			params.contactState = data.contactState;
			params.contactEndDate = endTime;
			params.responsibleUserId = Ext.isObject(data.responsibleUser) ? data.responsibleUser.id : data.responsibleUser;
			params.contactCategoryId = Ext.isObject(data.contactCategory) ? data.contactCategory.id : data.contactCategory;

			if (contactTargetType === PSAFS.EnumMetadata.contact.ContactTargetType.constants.CUSTOMER.name) {
				customerId = Ext.isObject(data.customer) ? data.customer.id : data.customer;
			} else {
				dealerId = Ext.isObject(data.dealer) ? data.dealer.id : data.dealer;
			}

			params.dealerId = dealerId;
			params.customerId = customerId;
			params['mandantContext'] = vm.get('mandantContext');
		}

		return params;
	},

	onOpenContactDetailTab: function (contactId, otherMandantContactLink) {
		var me = this,
			v = this.getView(),
			vm = this.getViewModel();

		vm.notify();

		if (Ext.isObject(otherMandantContactLink)) {

			if (otherMandantContactLink.dataLinkPermissionLevel !== BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				return;
			}

			var mandant = otherMandantContactLink.userContextCode === PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.itemCode ?
				PSAFS.EnumMetadata.system.Mandant.constants.CITROEN.name : PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.name,
				userId = BC.User.userId;

			if (otherMandantContactLink.userLogged === false) {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'login/authorizeUser.json',
						params: {
							userId: userId,
							mandant: mandant
						},
						tContext: vm.get('tContext')
					})
					.then(function (result) {
							if (result.success) {
								me.doOpenLinkedMandantContact(contactId, otherMandantContactLink.userContextCode);
							}
						}
					).always(v.setLoading.bind(v, false))
					.done();
			} else {
				me.doOpenLinkedMandantContact(contactId, otherMandantContactLink.userContextCode);
			}
		} else {
			me.doOpenLinkedMandantContact(contactId, vm.get('mandantContext'));
		}
	},

	/**
	 * @private
	 * @param {String} customerId
	 * @param {String} mandantContext
	 */
	doOpenLinkedMandantContact: function (customerId, mandantContext) {
		var v = this.getView(),
			params = {
				viewModel: {
					data: {
						dataId: customerId,
						resolveOtherMandantCustomerLink: true,
						contactDetailTabMode: BC.utils.BehaviorUtils.modes.view,
						mandantContext: mandantContext
					}
				}
			},
			customerDetailsTabConfig = Ext.apply(params, v.getContactDetailTabConfig());

		PSAFS.MainTabPanel.openTab(customerDetailsTabConfig);
	},

	onCancel: function () {
		var me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
			if (btn === 'yes') {
				vm.set('contactDetailTabMode', BC.utils.BehaviorUtils.modes.view);
				vm.set('isClosedContactBtnClick', false);
				me.onRefresh();
			}
		});
	},

	onCustomerNameChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} data
			 */
			data = vm.get('contactDetailData');

		if (data.customerVieiwingPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {

			me.customerNameLinkRenderer(c, newVal);
		} else {
			c.setRawValue('<div data-qtip= "' + newVal + '">' + newVal + '</div>');
		}
	},

	customerNameLinkRenderer: function (c, val) {
		var me = this;

		c.setRawValue(BC.utils.LinkUtils.generateLink(val, function () {
			var v = me.getView(),
				vm = me.getViewModel(),
				/**
				 * @type{PSAFS.contact.ContactDetailOTO} data
				 */
				data = vm.get('contactDetailData'),
				customerId = Ext.isObject(data) ? data.customerId : null;

			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							customerId: customerId,
							mandantContext: vm.get('mandantContext')
						}
					}
				},
				v.getCustomerDetailTabConfig())
			)
		}, val));
	},

	onClickBtnClosed: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			contactEndTimeField = v.lookupReference('endTimeField'),
			contactStartTimeField = v.lookupReference('startTimeField'),
			contactStartDateField = v.lookupReference('contactStartDateField'),
			today = new Date();

		contactEndTimeField.allowBlank = false;

		contactStartDateField.setMaxValue(today);

		contactEndTimeField.validateValue(contactEndTimeField.getValue());
		vm.set('contactDetailData.' + PSAFS.modelGen.contact.ContactDetailOTOModel.metadata.contactState.name, PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.CLOSED.name);
		vm.set('contactDetailTabMode', BC.utils.BehaviorUtils.modes.edit);
		vm.notify();
		contactStartDateField.validate();
		contactStartTimeField.validate();
		vm.set('isClosedContactBtnClick', true);
	},

	isConfidentialFieldRenderer: function (val) {
		return val ?
			'<div data-qtip="' + val + '"><i class="isConfidential-icon isConfidential-true-icon"></i></div>' :
			'<div data-qtip="' + val + '"><i class="isConfidential-icon isConfidential-false-icon"></i></div>'
	},

	onContactTypeToggle: function (c) {
		var vm = this.getViewModel();
		vm.set('dialogRecord.' + PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactType.name, c.contactType.name);
	},

	isFormValid: function (form) {
		var v = this.getView(),
			isValid = true,
			fields = form.getForm().getFields();

		fields.each(function (field) {
			if (!field.isHidden || (field.isHidden && !field.isHidden())) {
				isValid = isValid && field.isValid();
			}
		});

		return isValid && v.lookupReference('endTimeField').getValidation();
	},

	onClickBtnGenerateContact: function () {
		var vm = this.getViewModel(),
			/**
			 * @type{PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				context: { mandantContext: vm.get('mandantContext') },
				requestConfig: {
					url: 'contact/generateContactReport.json',
					params: {
						mandantContext: vm.get('mandantContext'),
						contactId: contactDetailData.contactId
					},
					method: 'GET'
				}
			},
			true
		);
	},

	onClose: function () {
		this.getView().destroy();
	},

	trafficLightRenderer: function (value) {
		var val = Ext.isObject(value) ? value.id : null,
			cls;

		switch (val) {
			case PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.GREEN.name:
				cls = 'fa fa-circle green';
				break;

			case PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.YELLOW.name:
				cls = 'fa fa-circle yellow';
				break;

			case PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.RED.name:
				cls = 'fa fa-circle red';
				break;

			case PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.CLOSED.name:
				cls = 'fa fa-circle icon-boolean-column-closed';
				break;

			case PSAFS.EnumMetadata.contact.ContactTrafficLight.constants.PLANNED.name:
				cls = 'fa fa-circle icon-boolean-column-planned';
				break;
		}

		if (Ext.isObject(value)) {
			return '<i class="' + cls + '"></i>' + ' ' + value.text;
		}
	}
});
