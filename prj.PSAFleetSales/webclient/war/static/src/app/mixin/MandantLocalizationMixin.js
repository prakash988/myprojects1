/**
 * MandantLocalizationMixin allow to make mandant specifics localization automatically on the fly
 *  - It is used in {@link PSAFS.overrides.Component}
 *  - You can use localization resource.keys directly in your source code
 *  - A component checks attributes 'text', 'tooltip' and 'title' for  i18n.keys and replace their value with mandant specifics i18n.text
 *  - Sample - usage:
 *   {xtype: 'button', text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER}
 *        // result: the button.text will contain a mandant specifics value according the mandantContext stored in a related viewModel
 *
 *
 * @author petr.darbujan
 * @since 26.01.2018
 */
Ext.define('PSAFS.mixin.MandantLocalizationMixin', {
	extend: 'Ext.Mixin',

	mixinConfig: {
		before: {
			constructor: 'onBeforeConstruct',
			initComponent: 'onBeforeInitComponent'
		}
	},

	onBeforeConstruct: function () {
		if (!this.isComponent) {
			throw '`PSAFS.mixin.MandantLocalizationMixin` can be used only with component classes!';
		}
	},

	onBeforeInitComponent: function () {
		var vm = this.lookupViewModel();

		if (vm) {
			var mandantContext = this.lookupViewModel().get('mandantContext') || BC.Locale.variant || BC.loginMandant && BC.loginMandant.charAt(0);

			// text
			if (Ext.isObject(this.text) && this.text.getText) {
				this.setText(this.text.getText(BC.Locale.language, BC.Locale.country, mandantContext));
			}

			// fieldLabel
			if (Ext.isObject(this.fieldLabel) && this.fieldLabel.getText) {
				this.setFieldLabel(this.fieldLabel.getText(BC.Locale.language, BC.Locale.country, mandantContext));
			}

			// tooltip
			if (Ext.isObject(this.tooltip) && this.tooltip.getText) {
				var tooltip = this.tooltip.getText(BC.Locale.language, BC.Locale.country, mandantContext);

				(this.setTooltip)      // GridColumn do not have setter for tooltip field
					? this.setTooltip(tooltip)
					: this.tooltip = tooltip;
			}

			// title
			if (Ext.isObject(this.title) && this.title.getText) {
				//this.setTitle(this.title.getText(BC.Locale.language, BC.Locale.country, mandantContext));
				// we can not call this.setTitle because Ext.field.Container implementation
				this.title = this.title.getText(BC.Locale.language, BC.Locale.country, mandantContext);
			}

			// emptyText
			if (Ext.isObject(this.emptyText) && this.getEmptyText) {
				this.setEmptyText(this.emptyText.getText(BC.Locale.language, BC.Locale.country, mandantContext));
			}

			// boxLabel
			if (Ext.isObject(this.boxLabel) && this.boxLabel.getText) {
				this.setBoxLabel(this.boxLabel.getText(BC.Locale.language, BC.Locale.country, mandantContext));
			}
		}
	}
});