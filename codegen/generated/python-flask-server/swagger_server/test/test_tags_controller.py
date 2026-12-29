# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.list_response_model_preview import ListResponseModelPreview  # noqa: E501
from swagger_server.models.list_response_string import ListResponseString  # noqa: E501
from swagger_server.test import BaseTestCase


class TestTagsController(BaseTestCase):
    """TagsController integration test stubs"""

    def test_list6(self):
        """Test case for list6

        Lister les tags
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/tags',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list7(self):
        """Test case for list7

        Lister les tags
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/tags',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_models2(self):
        """Test case for models2

        Lister les modèles d'un tag
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/tags/{tag}/models'.format(tag='tag_example'),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_models3(self):
        """Test case for models3

        Lister les modèles d'un tag
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/tags/{tag}/models'.format(tag='tag_example'),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
