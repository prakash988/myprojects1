/**
 *
 * @author adam.dressler
 * @since 07.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.HighlightWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscHighlightWidgetViewModel',

	formulas: {
		imageCss: {
			bind: {
				imageContainerWidth: '{imageContainerWidth}',
				imageOriginalHeight: '{highlightData.imageOriginalHeight}',
				imageOriginalWidth: '{highlightData.imageOriginalWidth}'
			},
			get: function (dimensions) {
				if (dimensions.imageContainerWidth && dimensions.imageOriginalHeight && dimensions.imageOriginalWidth) {
					var widthRatio = dimensions.imageContainerWidth / (dimensions.imageOriginalWidth / 100),
						newHeight = widthRatio * dimensions.imageOriginalHeight / 100,
						newDimensions = { newHeight: newHeight, newWidth: dimensions.imageContainerWidth };

					return newDimensions;
				}
			}
		}
	},

	data: {
		highlightData: null,
		imageContainerWidth: null
	}
});