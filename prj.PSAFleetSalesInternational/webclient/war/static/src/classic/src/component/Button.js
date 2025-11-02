/**
 * PSAFS specifics buttons - Action buttons in mandant color
 *
 * @author adam.dressler
 * @since 15.01.2018
 */
Ext.define('PSAFS.component.Button', function (Button) {

	const createFactoryFn = function (defaultConfig) {

		return function (config) {
			defaultConfig.xtype = Button.xtype;
			// defaultConfig.height = 32;

			if (Ext.isFunction(config)) {
				config = { handler: config };
			}

			config = Ext.apply({}, config, defaultConfig);

			if (config.bind && config.bind.modeBehavior) {
				delete config.modeBehavior;
			}

			if (!config.listeners) {
				config.listeners = {};
			}
			// PSAFSI-748 When button is disabled a we enable it its toolTip is gone
			config.listeners.enable = function (button) {
				if (button.tooltip) {
					button.setTooltip(button.tooltip);
				}
			}

			return config;
		}
	};

	return {
		extend: 'Ext.button.Button',
		alias: 'widget.psafsButton',

		statics: {

			/**
			 * Creates button Save.
			 *
			 * @param {Object[]}
			 * @return {BC.component.Button}
			 */
			createButton: createFactoryFn({
				highlight: true
			}),

			/**
			 * Creates button Save.
			 *
			 * @param {Object[]}
			 * @return {BC.component.Button}
			 */
			createButtonSave: createFactoryFn({
				iconCls: 'bc-button-save-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.save.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),

			/**
			 * Creates a cancel button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */

			createButtonCancel: createFactoryFn({
				iconCls: 'bc-button-close-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.cancel.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),


			/**
			 * Creates a close button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonClose: createFactoryFn({
				iconCls: 'bc-button-close-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.close.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			/**
			 * Creates a copy button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonCopy: createFactoryFn({
				iconCls: 'bc-button-copy-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.copy.LABEL
			}),


			/**
			 * Creates a delete button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonDelete: createFactoryFn({
				iconCls: 'bc-button-detailGrid-remove-icon',
				text: BC.i18n.text.common.btn.remove.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			/**
			 * Creates a Ecit button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonEdit: createFactoryFn({
				iconCls: 'bc-button-edit-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.edit.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			/**
			 * Creates a new button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonNew: createFactoryFn({
				iconCls: 'bc-button-detailGrid-add-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.neu.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonNewMultiple: createFactoryFn({
				iconCls: 'psafs-button-detailGrid-addMultiple-icon',
				highlight: true,
				text: EXT.i18n.Localizator.createKey(PSAFS, '$$component.Button.text.addMultiple.||Add Multiple##'),
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),



			createButtonOk: createFactoryFn({
				highlight: true,
				iconCls: 'bc-button-ok-icon',
				text: BC.i18n.text.common.btn.ok.LABEL
			}),

			createButtonGenerate: createFactoryFn({
				text: BC.i18n.text.common.btn.generation.LABEL,
				iconCls: 'fa fa-bolt fa-size-small fa-color-green',
				highlight: true
			}),

			createButtonRefresh: createFactoryFn({
				iconCls: 'bc-button-refresh-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.refresh.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonDetail: createFactoryFn({
				iconCls: 'bc-button-detailGrid-detail-icon',
				text: BC.i18n.text.common.btn.details.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonPrevious: createFactoryFn({
				iconCls: 'bc-button-previous-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.previous.LABEL
			}),

			createButtonNext: createFactoryFn({
				iconCls: 'bc-button-next-icon',
				text: BC.i18n.text.common.btn.next.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonChoose: createFactoryFn({
				iconCls: 'bc-button-choose-icon',
				highlight: true,
				text: BC.i18n.text.common.btn.choose.LABEL
			}),

			createButtonPdf: createFactoryFn({
				iconCls: 'bc-button-pdf-icon',
				highlight: true,
				text: 'Export'//BC.i18n.Localizator.createKey('BC.i18n', 'common.btn.import.LABEL|||Export')
			}),

			createButtonDownload: createFactoryFn({
				iconCls: 'icon-button-download',
				highlight: true,
				text: 'Download'
			}),

			createButtonAddCarModel: createFactoryFn({
				iconCls: 'bc-button-detailGrid-add-icon',
				text: undefined,
				tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.ADDCARMODEL,
				highlight: true,
				formLine: true,
				hidden: true
			}),

			createButtonAssignCarModel: createFactoryFn({
				iconCls: 'icon-button-assignCarModel',
				text: undefined,
				tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.ASSIGN_CAR_MODEL,
				highlight: true,
				formLine: true,
				disabled: true
			}),

			createButtonAddingCarModelList: createFactoryFn({
				iconCls: 'icon-button-addingCarModelList',
				text: undefined,
				tooltip: PSAFS.i18n.text.customer.contract.btn.tooltip.ADDING_CAR_MODEL_LIST,
				highlight: true,
				formLine: true,
				disabled: true
			}),

			createButtonSplit: createFactoryFn({
				text: 'Split',
				iconCls: 'fa fa-code-branch',
				highlight: true
			}),

			createButtonUp: createFactoryFn({
				iconCls: 'fa fa-arrow-up',
				text: PSAFS.i18n.text.common.button.up.LABEL,
				highlight: false
			}),

			createButtonDown: createFactoryFn({
				iconCls: 'fa fa-arrow-down',
				text: PSAFS.i18n.text.common.button.down.LABEL,
				highlight: false
			}),

		}
	}
});