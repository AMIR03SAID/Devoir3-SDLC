# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.api_error import ApiError  # noqa: E501
from swagger_server.models.model_create_request import ModelCreateRequest  # noqa: E501
from swagger_server.models.model_full import ModelFull  # noqa: E501
from swagger_server.models.model_update_request import ModelUpdateRequest  # noqa: E501
from swagger_server.test import BaseTestCase


class TestModelsController(BaseTestCase):
    """ModelsController integration test stubs"""

    def test_create2(self):
        """Test case for create2

        Créer un modèle
        """
        body = ModelCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_create3(self):
        """Test case for create3

        Créer un modèle
        """
        body = ModelCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete2(self):
        """Test case for delete2

        Supprimer un modèle
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete3(self):
        """Test case for delete3

        Supprimer un modèle
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_evaluations2(self):
        """Test case for evaluations2

        Lister les évaluations d'un modèle
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models/{id}/evaluations'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_evaluations3(self):
        """Test case for evaluations3

        Lister les évaluations d'un modèle
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models/{id}/evaluations'.format(id=789),
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get2(self):
        """Test case for get2

        Consulter un modèle (données complètes)
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get3(self):
        """Test case for get3

        Consulter un modèle (données complètes)
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list2(self):
        """Test case for list2

        Lister / rechercher les modèles
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('tag', 'tag_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list3(self):
        """Test case for list3

        Lister / rechercher les modèles
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('q', 'q_example'),
                        ('framework', 'framework_example'),
                        ('tag', 'tag_example'),
                        ('min_downloads', 789),
                        ('max_downloads', 789)]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_update2(self):
        """Test case for update2

        Modifier partiellement un modèle
        """
        body = ModelUpdateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/models/{id}'.format(id=789),
            method='PATCH',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_update3(self):
        """Test case for update3

        Modifier partiellement un modèle
        """
        body = ModelUpdateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/models/{id}'.format(id=789),
            method='PATCH',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
