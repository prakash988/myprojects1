/**
 * Override of Ext.window.Window with implemantation of UI changing based on user or mandant context
 *
 * @author adam.dressler
 * @since 22.11.2017
 */
Ext.define('PSAFS.overrides.Window', {
	override: 'Ext.window.Window',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	config: {
		/**
		 * @cfg (String) Used to determine which context is used to determine dialog UI.
		 *
		 * 'None' to use inline UI for dialog window
		 * 'mandant' to use BC.userContext (and ignore whatever came from BL)
		 *
		 * Default value is BC.tabContext (if it exist) if not BC.userContext is used
		 *
		 */
		defaultContext: null,

		useDefaultPadding: false
	},

	initComponent: function () {
		this.callParent(arguments);
		if (this.getUseDefaultPadding()){
			this.addCls('window-default-padding');
		}
	},

	beforeShow: function () {
		var window = this.callParent(arguments),
			// use ternary operator to check if viewModel exist before reading data from it. Otherwise it may fail during build
			mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;

		// for msgBoxes
		if (this.context && this.context.mandantContext){
			mandantContext = this.context.mandantContext
		}

		// for confirm dialog
		if (this.cfg && this.cfg.context){
			mandantContext = this.cfg.context.mandantContext
		}

		if (this.getDefaultContext() !== 'none') {
			this.setUI(this.getMandantUI(mandantContext));

			// singleton dialogs and its content is rendered before any mandantContext in known
			// the same applies for messageboxes
			if (this.isXType('messagebox') || this.singleton) {
				var buttons = this.query('button'), buttonUI;
				buttonUI = this.getButtonUI(mandantContext);
				buttons.forEach(function (button) {
					button.setUI(buttonUI);
				});
			}
		}

		return window
	},


	/**
	 * @private
	 * @param  {string} mandantContext
	 * @returns {string}
	 */
	getMandantUI: function (mandantContext) {
		return PSAFS.utils.MandantUtils.getMandantUI('dialog-window-ui-', mandantContext);
	},

	/**
	 * @private
	 * @param  {string} mandantContext
	 * @returns {string}
	 */
	getButtonUI: function (mandantContext) {
		return PSAFS.utils.MandantUtils.getMandantUI('detailTab-action-button-', mandantContext);
	}
});