/**
 * HDSM specifics buttons - Action buttons in mandant color
 *
 * @author adam.dressler
 * @since 15.01.2018
 */
Ext.define('HDSM.component.Button', function (Button) {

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

			return config;
		}
	};

	return {
		extend: 'Ext.button.Button',
		alias: 'widget.sdpButton',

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
				iconCls: 'icon-button-save',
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
				iconCls: 'icon-button-close',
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
				iconCls: 'icon-button-close',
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
				iconCls: 'icon-button-copy',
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
				iconCls: 'icon-button-detailGrid-remove',
				text: BC.i18n.text.common.btn.remove.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			/**
			 * Creates an Edit button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonEdit: createFactoryFn({
				iconCls: 'icon-button-edit',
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
				iconCls: 'icon-button-detailGrid-add',
				highlight: true,
				text: BC.i18n.text.common.btn.neu.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonOk: createFactoryFn({
				highlight: true,
				iconCls: 'icon-button-ok',
				text: BC.i18n.text.common.btn.ok.LABEL
			}),

			createButtonGenerate: createFactoryFn({
				text: BC.i18n.text.common.btn.generation.LABEL,
				iconCls: 'fa fa-bolt fa-size-small fa-color-green',
				highlight: true
			}),

			createButtonRefresh: createFactoryFn({
				iconCls: 'icon-button-refresh',
				highlight: true,
				text: BC.i18n.text.common.btn.refresh.LABEL,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonDetail: createFactoryFn({
				iconCls: 'icon-button-detailGrid-detail',
				text: BC.i18n.text.common.btn.details.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonPrevious: createFactoryFn({
				iconCls: 'icon-button-previous',
				highlight: true,
				text: BC.i18n.text.common.btn.previous.LABEL
			}),

			createButtonNext: createFactoryFn({
				iconCls: 'icon-button-next',
				text: BC.i18n.text.common.btn.next.LABEL,
				highlight: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			}),

			createButtonChoose: createFactoryFn({
				iconCls: 'icon-button-choose',
				highlight: true,
				text: BC.i18n.text.common.btn.choose.LABEL
			}),

			createButtonPdf: createFactoryFn({
				iconCls: 'icon-button-pdf',
				highlight: true,
				text: 'Export'//BC.i18n.Localizator.createKey('BC.i18n', 'common.btn.import.LABEL|||Export')
			}),

			/**
			 * Creates a grid-up-arrow button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonGridUp: createFactoryFn({
				iconCls: 'hdsm-icon-detailGrid-up',
				text: ''
			}),

			/**
			 * Creates a grid-down-arrow button.
			 *
			 * @param {Object/Function} config - Config object for the button. If a function is passed, it is considered the button's handler.
			 * @returns {Object} Button config
			 */
			createButtonGridDown: createFactoryFn({
				iconCls: 'hdsm-icon-detailGrid-down',
				text: ''
			})
		}
	}
});