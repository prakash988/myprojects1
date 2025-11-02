/**
 * Override of Ext.window.Window with implementation of UI changing based on benutzer or mandant context
 *
 * @author adam.dressler
 * @since 22.11.2017
 */
Ext.define('HDSM.overrides.Window', {
	override: 'Ext.window.Window',

	config: {
		/**
		 * @cfg (String) Used to determine which context is used to determine dialog UI.
		 *
		 * 'None' to use inline UI for dialog window
		 * 'mandant' to use BC.benutzerContext (and ignore whatever came from BL)
		 *
		 * Default value is BC.tabContext (if it exist) if not BC.benutzerContext is used
		 *
		 */
		defaultContext: null,

		useDefaultPadding: false
	},

	initComponent: function () {
		this.callParent(arguments);
		if (this.getUseDefaultPadding()) {
			this.addCls('window-default-padding');
		}
	},

	beforeShow: function () {
		const window = this.callParent(arguments);
		const currWinHeight = this.getMaxHeight();
		const height = Ext.getBody().getViewSize().height;

		// dymamic dialog height adjustment
		if (height && height > 100) {
			if (currWinHeight && currWinHeight > height) {
				//if the current height of the dialog window is greater than the screen height
				this.setHeight(height - 100);
			}
		}

		if (this.getDefaultContext() !== 'none') {
			this.setUI(this.getUI());
			if (this.isXType('messagebox') || this.singleton) {
				const buttons = this.query('button');
				const buttonUI = this.getButtonUI();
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
	getUI: function () {
		return 'dialog-window-ui';
	},

	/**
	 * @private
	 * @param  {string} mandantContext
	 * @returns {string}
	 */
	getButtonUI: function () {
		return 'detailTab-action-button';
	}
});